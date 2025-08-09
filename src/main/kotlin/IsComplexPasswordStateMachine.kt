class IsComplexPasswordStateMachine {
    private val specialChars = listOf('!', '@', '#', '$', '%', '&', '*')

    private inner class StartState : State {
        override fun testToken(char: Char): State =
            when {
                char.isUpperCase() -> HasUpperState()
                specialChars.contains(char) -> HasSpecialState()
                else -> this
            }
    }

    private inner class HasUpperState : State {
        override fun testToken(char: Char): State =
            if (specialChars.contains(char)) OnSpecialState() else this
    }

    private inner class HasSpecialState : State {
        override fun testToken(char: Char): State =
            if (char.isUpperCase()) ValidState() else this
    }

    private inner class OnSpecialState : State {
        override fun testToken(char: Char): State =
            if (specialChars.contains(char)) this else ValidState()
    }

    private inner class ValidState : State {
        override fun testToken(char: Char): State =
            if (specialChars.contains(char)) OnSpecialState() else this
    }

    fun isComplexPassword(input: String): Boolean {
        if (input.length < 8) return false

        var currentState: State = StartState()

        for (char in input) {
            currentState = currentState.testToken(char)
            if (currentState is InvalidState) break
        }

        return currentState is ValidState
    }
}

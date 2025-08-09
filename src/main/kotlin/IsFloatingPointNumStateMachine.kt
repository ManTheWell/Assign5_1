class IsFloatingPointNumStateMachine {
    private inner class StartState : State {
        override fun testToken(char: Char): State {
            return when (char) {
                in '1'..'9' -> PreDecimalState()
                '0' -> MustBeDecimalState()
                '.' -> PostDecimalState()
                else -> InvalidState()
            }
        }
    }

    private inner class PreDecimalState : State {
        override fun testToken(char: Char): State = when {
            char in '0'..'9' -> this
            char == '.' -> PostDecimalState()
            else -> InvalidState()
        }
    }

    private inner class MustBeDecimalState : State {
        override fun testToken(char: Char): State =
            if (char == '.') PostDecimalState() else InvalidState()
    }

    private inner class PostDecimalState : State {
        override fun testToken(char: Char): State =
            if (char in '0'..'9') ValidState() else InvalidState()
    }

    private inner class ValidState : State {
        override fun testToken(char: Char): State =
            if (char in '0'..'9') this else InvalidState()
    }

    fun isFloatingPoint(input: String): Boolean {
        var currentState: State = StartState()

        for (char in input) {
            currentState = currentState.testToken(char)
            if (currentState is InvalidState) break
        }

        return currentState is ValidState
    }
}
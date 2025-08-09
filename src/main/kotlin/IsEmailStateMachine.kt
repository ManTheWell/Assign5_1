class IsEmailStateMachine {
    private inner class StartState : State {
        override fun testToken(char: Char): State =
            if (char == ' ' || char == '@') InvalidState() else PreAtState()
    }

    private inner class PreAtState : State {
        override fun testToken(char: Char): State =
            when (char) {
                ' ' -> InvalidState()
                '@' -> PostAtState()
                else -> this
            }
    }

    private inner class PostAtState : State {
        override fun testToken(char: Char): State =
            if (char == ' ' || char == '@' || char == '.') InvalidState() else PrePeriodPostAtState()
    }

    private inner class PrePeriodPostAtState : State {
        override fun testToken(char: Char): State =
            when (char) {
                ' ', '@' -> InvalidState()
                '.' -> PostPeriodState()
                else -> this
            }
    }

    private inner class PostPeriodState : State {
        override fun testToken(char: Char): State =
            if (char == ' ' || char == '@' || char == '.') InvalidState() else ValidState()
    }

    private inner class ValidState : State {
        override fun testToken(char: Char): State =
            if (char == ' ' || char == '@' || char == '.') InvalidState() else this
    }

    fun isValidEmail(input: String): Boolean {
        if (input.isEmpty()) return false

        var currentState: State = StartState()

        for (char in input) {
            currentState = currentState.testToken(char)
            if (currentState is InvalidState) break
        }

        return currentState is ValidState
    }
}

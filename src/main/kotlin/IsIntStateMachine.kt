class IsIntStateMachine{
    private inner class StartState : State {
        override fun testToken(char: Char): State =
            if (char in '1'..'9') ProcessingState() else InvalidState()
    }

    private inner class ProcessingState : State {
        override fun testToken(char: Char): State =
            if (char in '0'..'9') this else InvalidState()
    }

    fun isInt(input: String): Boolean {
        if (input.isEmpty()) return false

        var currentState: State
        currentState = StartState()

        for (char in input) {
            currentState = currentState.testToken(char)
            if (currentState is InvalidState) break
        }

        return currentState !is InvalidState
    }
}
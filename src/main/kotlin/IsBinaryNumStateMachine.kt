class IsBinaryNumStateMachine {
    private inner class StartState : State {
        override fun testToken(char: Char): State =
            if (char == '1') One() else InvalidState()
    }

    private inner class One : State {
        override fun testToken(char: Char): State = when (char) {
            '1' -> this
            '0' -> Zero()
            else -> InvalidState()
        }
    }

    private inner class Zero : State {
        override fun testToken(char: Char): State = when (char) {
            '1' -> One()
            '0' -> this
            else -> InvalidState()
        }
    }

    fun isBinaryNumber(input: String): Boolean {
        if (input.isEmpty()) return false

        var currentState: State = StartState()

        for (char in input) {
            currentState = currentState.testToken(char)
            if (currentState is InvalidState) break
        }

        return currentState is One
    }
}

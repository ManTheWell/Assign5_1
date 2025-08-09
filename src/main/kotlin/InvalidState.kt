class InvalidState : State {
    override fun testToken(char: Char): State = this
}
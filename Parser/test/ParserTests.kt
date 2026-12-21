import io.holzfa.clui.parser.Application
import io.holzfa.clui.parser.Option
import io.holzfa.clui.parser.annotations.App
import io.holzfa.clui.parser.annotations.Metadata
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ParserTests {
    @Test
    fun fullParsing() {
        val arg = arrayOf("-c")
        val files = arrayOf("clui.c", "clui.o")
        Clui.parse(arg + files)

        assertEquals("Clui", Clui.meta.name)
        assertEquals("clui", Clui.meta.command)
        assertEquals("0.2.1", Clui.meta.version)

        assertTrue(Clui.errors.isEmpty())

        assertTrue(Clui.compile.isSet)
        assertEquals(files.toList(), Clui.compile.value)

        assertTrue(!Clui.help.isSet)
        assertEquals("", Clui.help.value)
    }
}

@App("Clui", "clui", "0.2.1")
object Clui: Application() {
    @Metadata("Compiles the specified project into an executable or library.")
    val compile by Option.Values("--compile; -c")

    @Metadata("Shows this help message.")
    val help by Option.Value("--help; -h")
}
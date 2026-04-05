// Generated from c:/Users/Derek/eclipse-workspace/CompilerProj/src/minilang/MiniLang.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class MiniLangLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, TYPE=14, ID=15, INT=16, STRING=17, 
		WS=18, LINE_COMMENT=19, BLOCK_COMMENT=20;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"T__0", "T__1", "T__2", "T__3", "T__4", "T__5", "T__6", "T__7", "T__8", 
			"T__9", "T__10", "T__11", "T__12", "TYPE", "ID", "INT", "STRING", "WS", 
			"LINE_COMMENT", "BLOCK_COMMENT"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "','", "'='", "'\\u0686\\u0627\\u067E\\u06A9\\u0631\\u062F\\u0646'", 
			"'('", "')'", "'agar'", "'{'", "'}'", "'jga'", "'katek'", "'garanawa'", 
			"'+'", "'-'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, "TYPE", "ID", "INT", "STRING", "WS", "LINE_COMMENT", "BLOCK_COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}


	public MiniLangLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "MiniLang.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0014\u009d\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0001\u0000\u0001\u0000"+
		"\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003\re\b\r\u0001"+
		"\u000e\u0001\u000e\u0005\u000ei\b\u000e\n\u000e\f\u000el\t\u000e\u0001"+
		"\u000f\u0004\u000fo\b\u000f\u000b\u000f\f\u000fp\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0005\u0010w\b\u0010\n\u0010\f\u0010z\t\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0011\u0004\u0011\u007f\b\u0011\u000b\u0011"+
		"\f\u0011\u0080\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0005\u0012\u0089\b\u0012\n\u0012\f\u0012\u008c\t\u0012\u0001"+
		"\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0005"+
		"\u0013\u0094\b\u0013\n\u0013\f\u0013\u0097\t\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0095\u0000\u0014\u0001\u0001"+
		"\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r\u0007\u000f"+
		"\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u001b\u000e\u001d\u000f"+
		"\u001f\u0010!\u0011#\u0012%\u0013\'\u0014\u0001\u0000\u0006\u0003\u0000"+
		"AZ__az\u0004\u000009AZ__az\u0001\u000009\u0002\u0000\"\"\\\\\u0003\u0000"+
		"\t\n\r\r  \u0002\u0000\n\n\r\r\u00a4\u0000\u0001\u0001\u0000\u0000\u0000"+
		"\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000"+
		"\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000"+
		"\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f"+
		"\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013"+
		"\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017"+
		"\u0001\u0000\u0000\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b"+
		"\u0001\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f"+
		"\u0001\u0000\u0000\u0000\u0000!\u0001\u0000\u0000\u0000\u0000#\u0001\u0000"+
		"\u0000\u0000\u0000%\u0001\u0000\u0000\u0000\u0000\'\u0001\u0000\u0000"+
		"\u0000\u0001)\u0001\u0000\u0000\u0000\u0003+\u0001\u0000\u0000\u0000\u0005"+
		"-\u0001\u0000\u0000\u0000\u00075\u0001\u0000\u0000\u0000\t7\u0001\u0000"+
		"\u0000\u0000\u000b9\u0001\u0000\u0000\u0000\r>\u0001\u0000\u0000\u0000"+
		"\u000f@\u0001\u0000\u0000\u0000\u0011B\u0001\u0000\u0000\u0000\u0013F"+
		"\u0001\u0000\u0000\u0000\u0015L\u0001\u0000\u0000\u0000\u0017U\u0001\u0000"+
		"\u0000\u0000\u0019W\u0001\u0000\u0000\u0000\u001bd\u0001\u0000\u0000\u0000"+
		"\u001df\u0001\u0000\u0000\u0000\u001fn\u0001\u0000\u0000\u0000!r\u0001"+
		"\u0000\u0000\u0000#~\u0001\u0000\u0000\u0000%\u0084\u0001\u0000\u0000"+
		"\u0000\'\u008f\u0001\u0000\u0000\u0000)*\u0005,\u0000\u0000*\u0002\u0001"+
		"\u0000\u0000\u0000+,\u0005=\u0000\u0000,\u0004\u0001\u0000\u0000\u0000"+
		"-.\u0005\u0686\u0000\u0000./\u0005\u0627\u0000\u0000/0\u0005\u067e\u0000"+
		"\u000001\u0005\u06a9\u0000\u000012\u0005\u0631\u0000\u000023\u0005\u062f"+
		"\u0000\u000034\u0005\u0646\u0000\u00004\u0006\u0001\u0000\u0000\u0000"+
		"56\u0005(\u0000\u00006\b\u0001\u0000\u0000\u000078\u0005)\u0000\u0000"+
		"8\n\u0001\u0000\u0000\u00009:\u0005a\u0000\u0000:;\u0005g\u0000\u0000"+
		";<\u0005a\u0000\u0000<=\u0005r\u0000\u0000=\f\u0001\u0000\u0000\u0000"+
		">?\u0005{\u0000\u0000?\u000e\u0001\u0000\u0000\u0000@A\u0005}\u0000\u0000"+
		"A\u0010\u0001\u0000\u0000\u0000BC\u0005j\u0000\u0000CD\u0005g\u0000\u0000"+
		"DE\u0005a\u0000\u0000E\u0012\u0001\u0000\u0000\u0000FG\u0005k\u0000\u0000"+
		"GH\u0005a\u0000\u0000HI\u0005t\u0000\u0000IJ\u0005e\u0000\u0000JK\u0005"+
		"k\u0000\u0000K\u0014\u0001\u0000\u0000\u0000LM\u0005g\u0000\u0000MN\u0005"+
		"a\u0000\u0000NO\u0005r\u0000\u0000OP\u0005a\u0000\u0000PQ\u0005n\u0000"+
		"\u0000QR\u0005a\u0000\u0000RS\u0005w\u0000\u0000ST\u0005a\u0000\u0000"+
		"T\u0016\u0001\u0000\u0000\u0000UV\u0005+\u0000\u0000V\u0018\u0001\u0000"+
		"\u0000\u0000WX\u0005-\u0000\u0000X\u001a\u0001\u0000\u0000\u0000YZ\u0005"+
		"z\u0000\u0000Z[\u0005h\u0000\u0000[\\\u0005m\u0000\u0000\\]\u0005a\u0000"+
		"\u0000]^\u0005r\u0000\u0000^e\u0005a\u0000\u0000_`\u0005n\u0000\u0000"+
		"`a\u0005w\u0000\u0000ab\u0005s\u0000\u0000bc\u0005i\u0000\u0000ce\u0005"+
		"n\u0000\u0000dY\u0001\u0000\u0000\u0000d_\u0001\u0000\u0000\u0000e\u001c"+
		"\u0001\u0000\u0000\u0000fj\u0007\u0000\u0000\u0000gi\u0007\u0001\u0000"+
		"\u0000hg\u0001\u0000\u0000\u0000il\u0001\u0000\u0000\u0000jh\u0001\u0000"+
		"\u0000\u0000jk\u0001\u0000\u0000\u0000k\u001e\u0001\u0000\u0000\u0000"+
		"lj\u0001\u0000\u0000\u0000mo\u0007\u0002\u0000\u0000nm\u0001\u0000\u0000"+
		"\u0000op\u0001\u0000\u0000\u0000pn\u0001\u0000\u0000\u0000pq\u0001\u0000"+
		"\u0000\u0000q \u0001\u0000\u0000\u0000rx\u0005\"\u0000\u0000sw\b\u0003"+
		"\u0000\u0000tu\u0005\\\u0000\u0000uw\t\u0000\u0000\u0000vs\u0001\u0000"+
		"\u0000\u0000vt\u0001\u0000\u0000\u0000wz\u0001\u0000\u0000\u0000xv\u0001"+
		"\u0000\u0000\u0000xy\u0001\u0000\u0000\u0000y{\u0001\u0000\u0000\u0000"+
		"zx\u0001\u0000\u0000\u0000{|\u0005\"\u0000\u0000|\"\u0001\u0000\u0000"+
		"\u0000}\u007f\u0007\u0004\u0000\u0000~}\u0001\u0000\u0000\u0000\u007f"+
		"\u0080\u0001\u0000\u0000\u0000\u0080~\u0001\u0000\u0000\u0000\u0080\u0081"+
		"\u0001\u0000\u0000\u0000\u0081\u0082\u0001\u0000\u0000\u0000\u0082\u0083"+
		"\u0006\u0011\u0000\u0000\u0083$\u0001\u0000\u0000\u0000\u0084\u0085\u0005"+
		"/\u0000\u0000\u0085\u0086\u0005/\u0000\u0000\u0086\u008a\u0001\u0000\u0000"+
		"\u0000\u0087\u0089\b\u0005\u0000\u0000\u0088\u0087\u0001\u0000\u0000\u0000"+
		"\u0089\u008c\u0001\u0000\u0000\u0000\u008a\u0088\u0001\u0000\u0000\u0000"+
		"\u008a\u008b\u0001\u0000\u0000\u0000\u008b\u008d\u0001\u0000\u0000\u0000"+
		"\u008c\u008a\u0001\u0000\u0000\u0000\u008d\u008e\u0006\u0012\u0000\u0000"+
		"\u008e&\u0001\u0000\u0000\u0000\u008f\u0090\u0005/\u0000\u0000\u0090\u0091"+
		"\u0005*\u0000\u0000\u0091\u0095\u0001\u0000\u0000\u0000\u0092\u0094\t"+
		"\u0000\u0000\u0000\u0093\u0092\u0001\u0000\u0000\u0000\u0094\u0097\u0001"+
		"\u0000\u0000\u0000\u0095\u0096\u0001\u0000\u0000\u0000\u0095\u0093\u0001"+
		"\u0000\u0000\u0000\u0096\u0098\u0001\u0000\u0000\u0000\u0097\u0095\u0001"+
		"\u0000\u0000\u0000\u0098\u0099\u0005*\u0000\u0000\u0099\u009a\u0005/\u0000"+
		"\u0000\u009a\u009b\u0001\u0000\u0000\u0000\u009b\u009c\u0006\u0013\u0000"+
		"\u0000\u009c(\u0001\u0000\u0000\u0000\t\u0000djpvx\u0080\u008a\u0095\u0001"+
		"\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}
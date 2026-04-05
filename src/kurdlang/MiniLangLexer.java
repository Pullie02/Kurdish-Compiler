// Generated from MiniLang.g4 by ANTLR 4.13.1
package kurdlang;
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
			null, "','", "'='", "'chapkrdn'", "'('", "')'", "'agar'", "'{'", "'}'", 
			"'jga'", "'katek'", "'garanawa'", "'+'", "'-'"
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
		"\u0004\u0000\u0014\u009e\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0001\u0000\u0001\u0000"+
		"\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003"+
		"\rf\b\r\u0001\u000e\u0001\u000e\u0005\u000ej\b\u000e\n\u000e\f\u000em"+
		"\t\u000e\u0001\u000f\u0004\u000fp\b\u000f\u000b\u000f\f\u000fq\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0005\u0010x\b\u0010\n\u0010\f\u0010"+
		"{\t\u0010\u0001\u0010\u0001\u0010\u0001\u0011\u0004\u0011\u0080\b\u0011"+
		"\u000b\u0011\f\u0011\u0081\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0005\u0012\u008a\b\u0012\n\u0012\f\u0012\u008d"+
		"\t\u0012\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0005\u0013\u0095\b\u0013\n\u0013\f\u0013\u0098\t\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0096\u0000\u0014"+
		"\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r"+
		"\u0007\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u001b\u000e"+
		"\u001d\u000f\u001f\u0010!\u0011#\u0012%\u0013\'\u0014\u0001\u0000\u0006"+
		"\u0003\u0000AZ__az\u0004\u000009AZ__az\u0001\u000009\u0002\u0000\"\"\\"+
		"\\\u0003\u0000\t\n\r\r  \u0002\u0000\n\n\r\r\u00a5\u0000\u0001\u0001\u0000"+
		"\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000"+
		"\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000"+
		"\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000"+
		"\u0000\u000f\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000"+
		"\u0000\u0013\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000"+
		"\u0000\u0017\u0001\u0000\u0000\u0000\u0000\u0019\u0001\u0000\u0000\u0000"+
		"\u0000\u001b\u0001\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000"+
		"\u0000\u001f\u0001\u0000\u0000\u0000\u0000!\u0001\u0000\u0000\u0000\u0000"+
		"#\u0001\u0000\u0000\u0000\u0000%\u0001\u0000\u0000\u0000\u0000\'\u0001"+
		"\u0000\u0000\u0000\u0001)\u0001\u0000\u0000\u0000\u0003+\u0001\u0000\u0000"+
		"\u0000\u0005-\u0001\u0000\u0000\u0000\u00076\u0001\u0000\u0000\u0000\t"+
		"8\u0001\u0000\u0000\u0000\u000b:\u0001\u0000\u0000\u0000\r?\u0001\u0000"+
		"\u0000\u0000\u000fA\u0001\u0000\u0000\u0000\u0011C\u0001\u0000\u0000\u0000"+
		"\u0013G\u0001\u0000\u0000\u0000\u0015M\u0001\u0000\u0000\u0000\u0017V"+
		"\u0001\u0000\u0000\u0000\u0019X\u0001\u0000\u0000\u0000\u001be\u0001\u0000"+
		"\u0000\u0000\u001dg\u0001\u0000\u0000\u0000\u001fo\u0001\u0000\u0000\u0000"+
		"!s\u0001\u0000\u0000\u0000#\u007f\u0001\u0000\u0000\u0000%\u0085\u0001"+
		"\u0000\u0000\u0000\'\u0090\u0001\u0000\u0000\u0000)*\u0005,\u0000\u0000"+
		"*\u0002\u0001\u0000\u0000\u0000+,\u0005=\u0000\u0000,\u0004\u0001\u0000"+
		"\u0000\u0000-.\u0005c\u0000\u0000./\u0005h\u0000\u0000/0\u0005a\u0000"+
		"\u000001\u0005p\u0000\u000012\u0005k\u0000\u000023\u0005r\u0000\u0000"+
		"34\u0005d\u0000\u000045\u0005n\u0000\u00005\u0006\u0001\u0000\u0000\u0000"+
		"67\u0005(\u0000\u00007\b\u0001\u0000\u0000\u000089\u0005)\u0000\u0000"+
		"9\n\u0001\u0000\u0000\u0000:;\u0005a\u0000\u0000;<\u0005g\u0000\u0000"+
		"<=\u0005a\u0000\u0000=>\u0005r\u0000\u0000>\f\u0001\u0000\u0000\u0000"+
		"?@\u0005{\u0000\u0000@\u000e\u0001\u0000\u0000\u0000AB\u0005}\u0000\u0000"+
		"B\u0010\u0001\u0000\u0000\u0000CD\u0005j\u0000\u0000DE\u0005g\u0000\u0000"+
		"EF\u0005a\u0000\u0000F\u0012\u0001\u0000\u0000\u0000GH\u0005k\u0000\u0000"+
		"HI\u0005a\u0000\u0000IJ\u0005t\u0000\u0000JK\u0005e\u0000\u0000KL\u0005"+
		"k\u0000\u0000L\u0014\u0001\u0000\u0000\u0000MN\u0005g\u0000\u0000NO\u0005"+
		"a\u0000\u0000OP\u0005r\u0000\u0000PQ\u0005a\u0000\u0000QR\u0005n\u0000"+
		"\u0000RS\u0005a\u0000\u0000ST\u0005w\u0000\u0000TU\u0005a\u0000\u0000"+
		"U\u0016\u0001\u0000\u0000\u0000VW\u0005+\u0000\u0000W\u0018\u0001\u0000"+
		"\u0000\u0000XY\u0005-\u0000\u0000Y\u001a\u0001\u0000\u0000\u0000Z[\u0005"+
		"z\u0000\u0000[\\\u0005h\u0000\u0000\\]\u0005m\u0000\u0000]^\u0005a\u0000"+
		"\u0000^_\u0005r\u0000\u0000_f\u0005a\u0000\u0000`a\u0005n\u0000\u0000"+
		"ab\u0005w\u0000\u0000bc\u0005s\u0000\u0000cd\u0005i\u0000\u0000df\u0005"+
		"n\u0000\u0000eZ\u0001\u0000\u0000\u0000e`\u0001\u0000\u0000\u0000f\u001c"+
		"\u0001\u0000\u0000\u0000gk\u0007\u0000\u0000\u0000hj\u0007\u0001\u0000"+
		"\u0000ih\u0001\u0000\u0000\u0000jm\u0001\u0000\u0000\u0000ki\u0001\u0000"+
		"\u0000\u0000kl\u0001\u0000\u0000\u0000l\u001e\u0001\u0000\u0000\u0000"+
		"mk\u0001\u0000\u0000\u0000np\u0007\u0002\u0000\u0000on\u0001\u0000\u0000"+
		"\u0000pq\u0001\u0000\u0000\u0000qo\u0001\u0000\u0000\u0000qr\u0001\u0000"+
		"\u0000\u0000r \u0001\u0000\u0000\u0000sy\u0005\"\u0000\u0000tx\b\u0003"+
		"\u0000\u0000uv\u0005\\\u0000\u0000vx\t\u0000\u0000\u0000wt\u0001\u0000"+
		"\u0000\u0000wu\u0001\u0000\u0000\u0000x{\u0001\u0000\u0000\u0000yw\u0001"+
		"\u0000\u0000\u0000yz\u0001\u0000\u0000\u0000z|\u0001\u0000\u0000\u0000"+
		"{y\u0001\u0000\u0000\u0000|}\u0005\"\u0000\u0000}\"\u0001\u0000\u0000"+
		"\u0000~\u0080\u0007\u0004\u0000\u0000\u007f~\u0001\u0000\u0000\u0000\u0080"+
		"\u0081\u0001\u0000\u0000\u0000\u0081\u007f\u0001\u0000\u0000\u0000\u0081"+
		"\u0082\u0001\u0000\u0000\u0000\u0082\u0083\u0001\u0000\u0000\u0000\u0083"+
		"\u0084\u0006\u0011\u0000\u0000\u0084$\u0001\u0000\u0000\u0000\u0085\u0086"+
		"\u0005/\u0000\u0000\u0086\u0087\u0005/\u0000\u0000\u0087\u008b\u0001\u0000"+
		"\u0000\u0000\u0088\u008a\b\u0005\u0000\u0000\u0089\u0088\u0001\u0000\u0000"+
		"\u0000\u008a\u008d\u0001\u0000\u0000\u0000\u008b\u0089\u0001\u0000\u0000"+
		"\u0000\u008b\u008c\u0001\u0000\u0000\u0000\u008c\u008e\u0001\u0000\u0000"+
		"\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008e\u008f\u0006\u0012\u0000"+
		"\u0000\u008f&\u0001\u0000\u0000\u0000\u0090\u0091\u0005/\u0000\u0000\u0091"+
		"\u0092\u0005*\u0000\u0000\u0092\u0096\u0001\u0000\u0000\u0000\u0093\u0095"+
		"\t\u0000\u0000\u0000\u0094\u0093\u0001\u0000\u0000\u0000\u0095\u0098\u0001"+
		"\u0000\u0000\u0000\u0096\u0097\u0001\u0000\u0000\u0000\u0096\u0094\u0001"+
		"\u0000\u0000\u0000\u0097\u0099\u0001\u0000\u0000\u0000\u0098\u0096\u0001"+
		"\u0000\u0000\u0000\u0099\u009a\u0005*\u0000\u0000\u009a\u009b\u0005/\u0000"+
		"\u0000\u009b\u009c\u0001\u0000\u0000\u0000\u009c\u009d\u0006\u0013\u0000"+
		"\u0000\u009d(\u0001\u0000\u0000\u0000\t\u0000ekqwy\u0081\u008b\u0096\u0001"+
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
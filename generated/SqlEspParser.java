// Generated from SqlEspParser.g4 by ANTLR 4.13.0
package generated;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class SqlEspParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.0", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		SELECCIONAR=1, INSERTAR=2, ACTUALIZAR=3, ELIMINAR=4, CREAR=5, TABLA=6, 
		VISTA=7, INDICE=8, ALTERAR=9, COLUMNA=10, DE=11, DONDE=12, EN=13, VALORES=14, 
		ASIGNAR=15, DISTINTO=16, AGRUPAR=17, POR=18, TENER=19, ORDENAR=20, ASCENDENTE=21, 
		DESCENDENTE=22, LIMITAR=23, SALTAR=24, UNIR=25, UNIR_INTERNO=26, UNIR_IZQUIERDA=27, 
		UNIR_DERECHA=28, UNIR_EXTERNO=29, UNIR_CRUZADO=30, Y=31, O=32, NO=33, 
		IGUAL=34, MAYOR=35, MENOR=36, MAYORIGUAL=37, MENORIGUAL=38, DIFERENTE=39, 
		MAS=40, MENOS=41, MULTIPLICAR=42, DIVIDIR=43, MODULO=44, ENTRE=45, COMO=46, 
		ES=47, NULO=48, EXISTIR=49, SUMA=50, CONTAR=51, PROMEDIO=52, MINIMO=53, 
		MAXIMO=54, CONCA=55, LONGITUD=56, SUPERIOR=57, INFERIOR=58, REDONDEAR=59, 
		ABSOLUTO=60, ENTERO=61, GRANDE=62, PEQUENO=63, MEDIANO=64, DECIMAL=65, 
		FLOTANTE=66, DOBLE=67, DINERO=68, TEXTO=69, CARACTER=70, LARGO=71, FECHA=72, 
		HORA=73, MARCA_TIEMPO=74, DATETIME=75, BOOLEANO=76, JSON=77, UUID=78, 
		BINARIO=79, RESTRICCION=80, CLAVE_PRIMARIA=81, CLAVE_EXTRANJERA=82, UNICO=83, 
		MOSTRAR=84, USAR=85, COMO_ALIAS=86, UNION=87, INTERSECCION=88, EXCEPTO=89, 
		TRANSACCION=90, COMENZAR=91, CONFIRMAR=92, DESHACER=93, VERDADERO=94, 
		FALSO=95, COMA=96, PUNTO_COMA=97, PARIZQ=98, PARDER=99, PUNTO=100, CORCHETE_IZQ=101, 
		CORCHETE_DER=102, AMPERSAND=103, PIPE=104, ARROBA=105, DOS_PUNTOS=106, 
		NUMERO_HEX=107, IDENTIFICADOR_INVALIDO=108, NUMERO=109, STRING=110, STRING_SIMPLE=111, 
		COMENTARIO_LINEA=112, COMENTARIO_BLOQUE=113, IDENTIFICADOR=114, IDENTIFICADOR_COMILLAS=115, 
		IDENTIFICADOR_CORCHETES=116, WS=117;
	public static final int
		RULE_programa = 0, RULE_sentencia = 1, RULE_seleccion = 2, RULE_listaCampos = 3, 
		RULE_campo = 4, RULE_funcionAgregacion = 5, RULE_tabla = 6, RULE_uniones = 7, 
		RULE_dondeClause = 8, RULE_condicion = 9, RULE_condicionOr = 10, RULE_condicionAnd = 11, 
		RULE_condicionSimple = 12, RULE_condicionBase = 13, RULE_operador = 14, 
		RULE_valor = 15, RULE_listaValores = 16, RULE_agruparClause = 17, RULE_listaAgrupacion = 18, 
		RULE_ordenarClause = 19, RULE_listaOrdenamiento = 20, RULE_ordenamiento = 21, 
		RULE_limitarClause = 22, RULE_insercion = 23, RULE_listaColumnas = 24, 
		RULE_listaValoresInsert = 25, RULE_listaValoresIndividuales = 26, RULE_valorInsert = 27, 
		RULE_actualizacion = 28, RULE_listaAsignaciones = 29, RULE_asignacion = 30, 
		RULE_eliminacion = 31, RULE_creacion = 32, RULE_listaColumnasDefinicion = 33, 
		RULE_definicionColumna = 34, RULE_tipoData = 35, RULE_restriccionesCampo = 36, 
		RULE_mostrarStmt = 37;
	private static String[] makeRuleNames() {
		return new String[] {
			"programa", "sentencia", "seleccion", "listaCampos", "campo", "funcionAgregacion", 
			"tabla", "uniones", "dondeClause", "condicion", "condicionOr", "condicionAnd", 
			"condicionSimple", "condicionBase", "operador", "valor", "listaValores", 
			"agruparClause", "listaAgrupacion", "ordenarClause", "listaOrdenamiento", 
			"ordenamiento", "limitarClause", "insercion", "listaColumnas", "listaValoresInsert", 
			"listaValoresIndividuales", "valorInsert", "actualizacion", "listaAsignaciones", 
			"asignacion", "eliminacion", "creacion", "listaColumnasDefinicion", "definicionColumna", 
			"tipoData", "restriccionesCampo", "mostrarStmt"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, "'='", "'>'", 
			"'<'", "'>='", "'<='", null, "'+'", "'-'", "'*'", "'/'", "'%'", null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, "'datetime'", null, "'json'", "'uuid'", 
			null, null, null, null, null, null, null, null, "'union'", null, null, 
			null, null, null, null, null, null, "','", "';'", "'('", "')'", "'.'", 
			"'['", "']'", "'&'", "'|'", "'@'", "':'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "SELECCIONAR", "INSERTAR", "ACTUALIZAR", "ELIMINAR", "CREAR", "TABLA", 
			"VISTA", "INDICE", "ALTERAR", "COLUMNA", "DE", "DONDE", "EN", "VALORES", 
			"ASIGNAR", "DISTINTO", "AGRUPAR", "POR", "TENER", "ORDENAR", "ASCENDENTE", 
			"DESCENDENTE", "LIMITAR", "SALTAR", "UNIR", "UNIR_INTERNO", "UNIR_IZQUIERDA", 
			"UNIR_DERECHA", "UNIR_EXTERNO", "UNIR_CRUZADO", "Y", "O", "NO", "IGUAL", 
			"MAYOR", "MENOR", "MAYORIGUAL", "MENORIGUAL", "DIFERENTE", "MAS", "MENOS", 
			"MULTIPLICAR", "DIVIDIR", "MODULO", "ENTRE", "COMO", "ES", "NULO", "EXISTIR", 
			"SUMA", "CONTAR", "PROMEDIO", "MINIMO", "MAXIMO", "CONCA", "LONGITUD", 
			"SUPERIOR", "INFERIOR", "REDONDEAR", "ABSOLUTO", "ENTERO", "GRANDE", 
			"PEQUENO", "MEDIANO", "DECIMAL", "FLOTANTE", "DOBLE", "DINERO", "TEXTO", 
			"CARACTER", "LARGO", "FECHA", "HORA", "MARCA_TIEMPO", "DATETIME", "BOOLEANO", 
			"JSON", "UUID", "BINARIO", "RESTRICCION", "CLAVE_PRIMARIA", "CLAVE_EXTRANJERA", 
			"UNICO", "MOSTRAR", "USAR", "COMO_ALIAS", "UNION", "INTERSECCION", "EXCEPTO", 
			"TRANSACCION", "COMENZAR", "CONFIRMAR", "DESHACER", "VERDADERO", "FALSO", 
			"COMA", "PUNTO_COMA", "PARIZQ", "PARDER", "PUNTO", "CORCHETE_IZQ", "CORCHETE_DER", 
			"AMPERSAND", "PIPE", "ARROBA", "DOS_PUNTOS", "NUMERO_HEX", "IDENTIFICADOR_INVALIDO", 
			"NUMERO", "STRING", "STRING_SIMPLE", "COMENTARIO_LINEA", "COMENTARIO_BLOQUE", 
			"IDENTIFICADOR", "IDENTIFICADOR_COMILLAS", "IDENTIFICADOR_CORCHETES", 
			"WS"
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

	@Override
	public String getGrammarFileName() { return "SqlEspParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public SqlEspParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramaContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(SqlEspParser.EOF, 0); }
		public List<SentenciaContext> sentencia() {
			return getRuleContexts(SentenciaContext.class);
		}
		public SentenciaContext sentencia(int i) {
			return getRuleContext(SentenciaContext.class,i);
		}
		public ProgramaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_programa; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitPrograma(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramaContext programa() throws RecognitionException {
		ProgramaContext _localctx = new ProgramaContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_programa);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(79);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 62L) != 0) || _la==MOSTRAR) {
				{
				{
				setState(76);
				sentencia();
				}
				}
				setState(81);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(82);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SentenciaContext extends ParserRuleContext {
		public SeleccionContext seleccion() {
			return getRuleContext(SeleccionContext.class,0);
		}
		public InsercionContext insercion() {
			return getRuleContext(InsercionContext.class,0);
		}
		public ActualizacionContext actualizacion() {
			return getRuleContext(ActualizacionContext.class,0);
		}
		public EliminacionContext eliminacion() {
			return getRuleContext(EliminacionContext.class,0);
		}
		public CreacionContext creacion() {
			return getRuleContext(CreacionContext.class,0);
		}
		public MostrarStmtContext mostrarStmt() {
			return getRuleContext(MostrarStmtContext.class,0);
		}
		public SentenciaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sentencia; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitSentencia(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SentenciaContext sentencia() throws RecognitionException {
		SentenciaContext _localctx = new SentenciaContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_sentencia);
		try {
			setState(90);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SELECCIONAR:
				enterOuterAlt(_localctx, 1);
				{
				setState(84);
				seleccion();
				}
				break;
			case INSERTAR:
				enterOuterAlt(_localctx, 2);
				{
				setState(85);
				insercion();
				}
				break;
			case ACTUALIZAR:
				enterOuterAlt(_localctx, 3);
				{
				setState(86);
				actualizacion();
				}
				break;
			case ELIMINAR:
				enterOuterAlt(_localctx, 4);
				{
				setState(87);
				eliminacion();
				}
				break;
			case CREAR:
				enterOuterAlt(_localctx, 5);
				{
				setState(88);
				creacion();
				}
				break;
			case MOSTRAR:
				enterOuterAlt(_localctx, 6);
				{
				setState(89);
				mostrarStmt();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SeleccionContext extends ParserRuleContext {
		public TerminalNode SELECCIONAR() { return getToken(SqlEspParser.SELECCIONAR, 0); }
		public ListaCamposContext listaCampos() {
			return getRuleContext(ListaCamposContext.class,0);
		}
		public TerminalNode DE() { return getToken(SqlEspParser.DE, 0); }
		public TablaContext tabla() {
			return getRuleContext(TablaContext.class,0);
		}
		public TerminalNode DISTINTO() { return getToken(SqlEspParser.DISTINTO, 0); }
		public List<UnionesContext> uniones() {
			return getRuleContexts(UnionesContext.class);
		}
		public UnionesContext uniones(int i) {
			return getRuleContext(UnionesContext.class,i);
		}
		public DondeClauseContext dondeClause() {
			return getRuleContext(DondeClauseContext.class,0);
		}
		public AgruparClauseContext agruparClause() {
			return getRuleContext(AgruparClauseContext.class,0);
		}
		public OrdenarClauseContext ordenarClause() {
			return getRuleContext(OrdenarClauseContext.class,0);
		}
		public LimitarClauseContext limitarClause() {
			return getRuleContext(LimitarClauseContext.class,0);
		}
		public SeleccionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_seleccion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitSeleccion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SeleccionContext seleccion() throws RecognitionException {
		SeleccionContext _localctx = new SeleccionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_seleccion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(92);
			match(SELECCIONAR);
			setState(94);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DISTINTO) {
				{
				setState(93);
				match(DISTINTO);
				}
			}

			setState(96);
			listaCampos();
			setState(97);
			match(DE);
			setState(98);
			tabla();
			setState(102);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2113929216L) != 0)) {
				{
				{
				setState(99);
				uniones();
				}
				}
				setState(104);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(106);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DONDE) {
				{
				setState(105);
				dondeClause();
				}
			}

			setState(109);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==AGRUPAR) {
				{
				setState(108);
				agruparClause();
				}
			}

			setState(112);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ORDENAR) {
				{
				setState(111);
				ordenarClause();
				}
			}

			setState(115);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LIMITAR) {
				{
				setState(114);
				limitarClause();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListaCamposContext extends ParserRuleContext {
		public List<CampoContext> campo() {
			return getRuleContexts(CampoContext.class);
		}
		public CampoContext campo(int i) {
			return getRuleContext(CampoContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(SqlEspParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(SqlEspParser.COMA, i);
		}
		public ListaCamposContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaCampos; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitListaCampos(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaCamposContext listaCampos() throws RecognitionException {
		ListaCamposContext _localctx = new ListaCamposContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_listaCampos);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(117);
			campo();
			setState(122);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(118);
				match(COMA);
				setState(119);
				campo();
				}
				}
				setState(124);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CampoContext extends ParserRuleContext {
		public TerminalNode MULTIPLICAR() { return getToken(SqlEspParser.MULTIPLICAR, 0); }
		public List<TerminalNode> IDENTIFICADOR() { return getTokens(SqlEspParser.IDENTIFICADOR); }
		public TerminalNode IDENTIFICADOR(int i) {
			return getToken(SqlEspParser.IDENTIFICADOR, i);
		}
		public TerminalNode COMO_ALIAS() { return getToken(SqlEspParser.COMO_ALIAS, 0); }
		public FuncionAgregacionContext funcionAgregacion() {
			return getRuleContext(FuncionAgregacionContext.class,0);
		}
		public CampoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_campo; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitCampo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CampoContext campo() throws RecognitionException {
		CampoContext _localctx = new CampoContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_campo);
		int _la;
		try {
			setState(132);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MULTIPLICAR:
				enterOuterAlt(_localctx, 1);
				{
				setState(125);
				match(MULTIPLICAR);
				}
				break;
			case IDENTIFICADOR:
				enterOuterAlt(_localctx, 2);
				{
				setState(126);
				match(IDENTIFICADOR);
				setState(129);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMO_ALIAS) {
					{
					setState(127);
					match(COMO_ALIAS);
					setState(128);
					match(IDENTIFICADOR);
					}
				}

				}
				break;
			case SUMA:
			case CONTAR:
			case PROMEDIO:
			case MINIMO:
			case MAXIMO:
			case CONCA:
			case LONGITUD:
			case SUPERIOR:
			case INFERIOR:
			case REDONDEAR:
			case ABSOLUTO:
				enterOuterAlt(_localctx, 3);
				{
				setState(131);
				funcionAgregacion();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FuncionAgregacionContext extends ParserRuleContext {
		public TerminalNode PARIZQ() { return getToken(SqlEspParser.PARIZQ, 0); }
		public TerminalNode IDENTIFICADOR() { return getToken(SqlEspParser.IDENTIFICADOR, 0); }
		public TerminalNode PARDER() { return getToken(SqlEspParser.PARDER, 0); }
		public TerminalNode SUMA() { return getToken(SqlEspParser.SUMA, 0); }
		public TerminalNode CONTAR() { return getToken(SqlEspParser.CONTAR, 0); }
		public TerminalNode PROMEDIO() { return getToken(SqlEspParser.PROMEDIO, 0); }
		public TerminalNode MINIMO() { return getToken(SqlEspParser.MINIMO, 0); }
		public TerminalNode MAXIMO() { return getToken(SqlEspParser.MAXIMO, 0); }
		public TerminalNode CONCA() { return getToken(SqlEspParser.CONCA, 0); }
		public TerminalNode LONGITUD() { return getToken(SqlEspParser.LONGITUD, 0); }
		public TerminalNode SUPERIOR() { return getToken(SqlEspParser.SUPERIOR, 0); }
		public TerminalNode INFERIOR() { return getToken(SqlEspParser.INFERIOR, 0); }
		public TerminalNode REDONDEAR() { return getToken(SqlEspParser.REDONDEAR, 0); }
		public TerminalNode ABSOLUTO() { return getToken(SqlEspParser.ABSOLUTO, 0); }
		public FuncionAgregacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcionAgregacion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitFuncionAgregacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FuncionAgregacionContext funcionAgregacion() throws RecognitionException {
		FuncionAgregacionContext _localctx = new FuncionAgregacionContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_funcionAgregacion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(134);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2304717109306851328L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(135);
			match(PARIZQ);
			setState(136);
			match(IDENTIFICADOR);
			setState(137);
			match(PARDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TablaContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFICADOR() { return getTokens(SqlEspParser.IDENTIFICADOR); }
		public TerminalNode IDENTIFICADOR(int i) {
			return getToken(SqlEspParser.IDENTIFICADOR, i);
		}
		public TerminalNode COMO_ALIAS() { return getToken(SqlEspParser.COMO_ALIAS, 0); }
		public TablaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tabla; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitTabla(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TablaContext tabla() throws RecognitionException {
		TablaContext _localctx = new TablaContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_tabla);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(139);
			match(IDENTIFICADOR);
			setState(142);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMO_ALIAS) {
				{
				setState(140);
				match(COMO_ALIAS);
				setState(141);
				match(IDENTIFICADOR);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UnionesContext extends ParserRuleContext {
		public TablaContext tabla() {
			return getRuleContext(TablaContext.class,0);
		}
		public TerminalNode UNIR_INTERNO() { return getToken(SqlEspParser.UNIR_INTERNO, 0); }
		public TerminalNode UNIR_IZQUIERDA() { return getToken(SqlEspParser.UNIR_IZQUIERDA, 0); }
		public TerminalNode UNIR_DERECHA() { return getToken(SqlEspParser.UNIR_DERECHA, 0); }
		public TerminalNode UNIR_EXTERNO() { return getToken(SqlEspParser.UNIR_EXTERNO, 0); }
		public TerminalNode UNIR_CRUZADO() { return getToken(SqlEspParser.UNIR_CRUZADO, 0); }
		public TerminalNode UNIR() { return getToken(SqlEspParser.UNIR, 0); }
		public TerminalNode ES() { return getToken(SqlEspParser.ES, 0); }
		public List<TerminalNode> IDENTIFICADOR() { return getTokens(SqlEspParser.IDENTIFICADOR); }
		public TerminalNode IDENTIFICADOR(int i) {
			return getToken(SqlEspParser.IDENTIFICADOR, i);
		}
		public TerminalNode IGUAL() { return getToken(SqlEspParser.IGUAL, 0); }
		public UnionesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_uniones; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitUniones(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UnionesContext uniones() throws RecognitionException {
		UnionesContext _localctx = new UnionesContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_uniones);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(144);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2113929216L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(145);
			tabla();
			setState(150);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ES) {
				{
				setState(146);
				match(ES);
				setState(147);
				match(IDENTIFICADOR);
				setState(148);
				match(IGUAL);
				setState(149);
				match(IDENTIFICADOR);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DondeClauseContext extends ParserRuleContext {
		public TerminalNode DONDE() { return getToken(SqlEspParser.DONDE, 0); }
		public CondicionContext condicion() {
			return getRuleContext(CondicionContext.class,0);
		}
		public DondeClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dondeClause; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitDondeClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DondeClauseContext dondeClause() throws RecognitionException {
		DondeClauseContext _localctx = new DondeClauseContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_dondeClause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(152);
			match(DONDE);
			setState(153);
			condicion();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CondicionContext extends ParserRuleContext {
		public CondicionOrContext condicionOr() {
			return getRuleContext(CondicionOrContext.class,0);
		}
		public CondicionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitCondicion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicionContext condicion() throws RecognitionException {
		CondicionContext _localctx = new CondicionContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_condicion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(155);
			condicionOr();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CondicionOrContext extends ParserRuleContext {
		public List<CondicionAndContext> condicionAnd() {
			return getRuleContexts(CondicionAndContext.class);
		}
		public CondicionAndContext condicionAnd(int i) {
			return getRuleContext(CondicionAndContext.class,i);
		}
		public List<TerminalNode> O() { return getTokens(SqlEspParser.O); }
		public TerminalNode O(int i) {
			return getToken(SqlEspParser.O, i);
		}
		public CondicionOrContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicionOr; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitCondicionOr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicionOrContext condicionOr() throws RecognitionException {
		CondicionOrContext _localctx = new CondicionOrContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_condicionOr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(157);
			condicionAnd();
			setState(162);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==O) {
				{
				{
				setState(158);
				match(O);
				setState(159);
				condicionAnd();
				}
				}
				setState(164);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CondicionAndContext extends ParserRuleContext {
		public List<CondicionSimpleContext> condicionSimple() {
			return getRuleContexts(CondicionSimpleContext.class);
		}
		public CondicionSimpleContext condicionSimple(int i) {
			return getRuleContext(CondicionSimpleContext.class,i);
		}
		public List<TerminalNode> Y() { return getTokens(SqlEspParser.Y); }
		public TerminalNode Y(int i) {
			return getToken(SqlEspParser.Y, i);
		}
		public CondicionAndContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicionAnd; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitCondicionAnd(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicionAndContext condicionAnd() throws RecognitionException {
		CondicionAndContext _localctx = new CondicionAndContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_condicionAnd);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(165);
			condicionSimple();
			setState(170);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==Y) {
				{
				{
				setState(166);
				match(Y);
				setState(167);
				condicionSimple();
				}
				}
				setState(172);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CondicionSimpleContext extends ParserRuleContext {
		public CondicionBaseContext condicionBase() {
			return getRuleContext(CondicionBaseContext.class,0);
		}
		public TerminalNode NO() { return getToken(SqlEspParser.NO, 0); }
		public CondicionSimpleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicionSimple; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitCondicionSimple(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicionSimpleContext condicionSimple() throws RecognitionException {
		CondicionSimpleContext _localctx = new CondicionSimpleContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_condicionSimple);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(174);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NO) {
				{
				setState(173);
				match(NO);
				}
			}

			setState(176);
			condicionBase();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CondicionBaseContext extends ParserRuleContext {
		public TerminalNode IDENTIFICADOR() { return getToken(SqlEspParser.IDENTIFICADOR, 0); }
		public OperadorContext operador() {
			return getRuleContext(OperadorContext.class,0);
		}
		public List<ValorContext> valor() {
			return getRuleContexts(ValorContext.class);
		}
		public ValorContext valor(int i) {
			return getRuleContext(ValorContext.class,i);
		}
		public TerminalNode ENTRE() { return getToken(SqlEspParser.ENTRE, 0); }
		public TerminalNode Y() { return getToken(SqlEspParser.Y, 0); }
		public TerminalNode EN() { return getToken(SqlEspParser.EN, 0); }
		public TerminalNode PARIZQ() { return getToken(SqlEspParser.PARIZQ, 0); }
		public ListaValoresContext listaValores() {
			return getRuleContext(ListaValoresContext.class,0);
		}
		public TerminalNode PARDER() { return getToken(SqlEspParser.PARDER, 0); }
		public TerminalNode COMO() { return getToken(SqlEspParser.COMO, 0); }
		public TerminalNode STRING() { return getToken(SqlEspParser.STRING, 0); }
		public TerminalNode STRING_SIMPLE() { return getToken(SqlEspParser.STRING_SIMPLE, 0); }
		public TerminalNode ES() { return getToken(SqlEspParser.ES, 0); }
		public TerminalNode NULO() { return getToken(SqlEspParser.NULO, 0); }
		public TerminalNode NO() { return getToken(SqlEspParser.NO, 0); }
		public CondicionContext condicion() {
			return getRuleContext(CondicionContext.class,0);
		}
		public CondicionBaseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_condicionBase; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitCondicionBase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CondicionBaseContext condicionBase() throws RecognitionException {
		CondicionBaseContext _localctx = new CondicionBaseContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_condicionBase);
		int _la;
		try {
			setState(208);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(178);
				match(IDENTIFICADOR);
				setState(179);
				operador();
				setState(180);
				valor();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(182);
				match(IDENTIFICADOR);
				setState(183);
				match(ENTRE);
				setState(184);
				valor();
				setState(185);
				match(Y);
				setState(186);
				valor();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(188);
				match(IDENTIFICADOR);
				setState(189);
				match(EN);
				setState(190);
				match(PARIZQ);
				setState(191);
				listaValores();
				setState(192);
				match(PARDER);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(194);
				match(IDENTIFICADOR);
				setState(195);
				match(COMO);
				setState(196);
				_la = _input.LA(1);
				if ( !(_la==STRING || _la==STRING_SIMPLE) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(197);
				match(IDENTIFICADOR);
				setState(198);
				match(ES);
				setState(199);
				match(NULO);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(200);
				match(IDENTIFICADOR);
				setState(201);
				match(NO);
				setState(202);
				match(ES);
				setState(203);
				match(NULO);
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(204);
				match(PARIZQ);
				setState(205);
				condicion();
				setState(206);
				match(PARDER);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OperadorContext extends ParserRuleContext {
		public TerminalNode IGUAL() { return getToken(SqlEspParser.IGUAL, 0); }
		public TerminalNode MAYOR() { return getToken(SqlEspParser.MAYOR, 0); }
		public TerminalNode MENOR() { return getToken(SqlEspParser.MENOR, 0); }
		public TerminalNode MAYORIGUAL() { return getToken(SqlEspParser.MAYORIGUAL, 0); }
		public TerminalNode MENORIGUAL() { return getToken(SqlEspParser.MENORIGUAL, 0); }
		public TerminalNode DIFERENTE() { return getToken(SqlEspParser.DIFERENTE, 0); }
		public OperadorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_operador; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitOperador(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OperadorContext operador() throws RecognitionException {
		OperadorContext _localctx = new OperadorContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_operador);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(210);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1082331758592L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValorContext extends ParserRuleContext {
		public TerminalNode NUMERO() { return getToken(SqlEspParser.NUMERO, 0); }
		public TerminalNode STRING() { return getToken(SqlEspParser.STRING, 0); }
		public TerminalNode STRING_SIMPLE() { return getToken(SqlEspParser.STRING_SIMPLE, 0); }
		public TerminalNode NUMERO_HEX() { return getToken(SqlEspParser.NUMERO_HEX, 0); }
		public TerminalNode IDENTIFICADOR() { return getToken(SqlEspParser.IDENTIFICADOR, 0); }
		public TerminalNode NULO() { return getToken(SqlEspParser.NULO, 0); }
		public TerminalNode VERDADERO() { return getToken(SqlEspParser.VERDADERO, 0); }
		public TerminalNode FALSO() { return getToken(SqlEspParser.FALSO, 0); }
		public ValorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valor; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitValor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValorContext valor() throws RecognitionException {
		ValorContext _localctx = new ValorContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_valor);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(212);
			_la = _input.LA(1);
			if ( !(_la==NULO || ((((_la - 94)) & ~0x3f) == 0 && ((1L << (_la - 94)) & 1286147L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListaValoresContext extends ParserRuleContext {
		public List<ValorContext> valor() {
			return getRuleContexts(ValorContext.class);
		}
		public ValorContext valor(int i) {
			return getRuleContext(ValorContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(SqlEspParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(SqlEspParser.COMA, i);
		}
		public ListaValoresContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaValores; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitListaValores(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaValoresContext listaValores() throws RecognitionException {
		ListaValoresContext _localctx = new ListaValoresContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_listaValores);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(214);
			valor();
			setState(219);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(215);
				match(COMA);
				setState(216);
				valor();
				}
				}
				setState(221);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AgruparClauseContext extends ParserRuleContext {
		public TerminalNode AGRUPAR() { return getToken(SqlEspParser.AGRUPAR, 0); }
		public TerminalNode POR() { return getToken(SqlEspParser.POR, 0); }
		public ListaAgrupacionContext listaAgrupacion() {
			return getRuleContext(ListaAgrupacionContext.class,0);
		}
		public TerminalNode TENER() { return getToken(SqlEspParser.TENER, 0); }
		public CondicionContext condicion() {
			return getRuleContext(CondicionContext.class,0);
		}
		public AgruparClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_agruparClause; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitAgruparClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AgruparClauseContext agruparClause() throws RecognitionException {
		AgruparClauseContext _localctx = new AgruparClauseContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_agruparClause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(222);
			match(AGRUPAR);
			setState(223);
			match(POR);
			setState(224);
			listaAgrupacion();
			setState(227);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TENER) {
				{
				setState(225);
				match(TENER);
				setState(226);
				condicion();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListaAgrupacionContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFICADOR() { return getTokens(SqlEspParser.IDENTIFICADOR); }
		public TerminalNode IDENTIFICADOR(int i) {
			return getToken(SqlEspParser.IDENTIFICADOR, i);
		}
		public List<TerminalNode> COMA() { return getTokens(SqlEspParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(SqlEspParser.COMA, i);
		}
		public ListaAgrupacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaAgrupacion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitListaAgrupacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaAgrupacionContext listaAgrupacion() throws RecognitionException {
		ListaAgrupacionContext _localctx = new ListaAgrupacionContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_listaAgrupacion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(229);
			match(IDENTIFICADOR);
			setState(234);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(230);
				match(COMA);
				setState(231);
				match(IDENTIFICADOR);
				}
				}
				setState(236);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OrdenarClauseContext extends ParserRuleContext {
		public TerminalNode ORDENAR() { return getToken(SqlEspParser.ORDENAR, 0); }
		public TerminalNode POR() { return getToken(SqlEspParser.POR, 0); }
		public ListaOrdenamientoContext listaOrdenamiento() {
			return getRuleContext(ListaOrdenamientoContext.class,0);
		}
		public OrdenarClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ordenarClause; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitOrdenarClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OrdenarClauseContext ordenarClause() throws RecognitionException {
		OrdenarClauseContext _localctx = new OrdenarClauseContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_ordenarClause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(237);
			match(ORDENAR);
			setState(238);
			match(POR);
			setState(239);
			listaOrdenamiento();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListaOrdenamientoContext extends ParserRuleContext {
		public List<OrdenamientoContext> ordenamiento() {
			return getRuleContexts(OrdenamientoContext.class);
		}
		public OrdenamientoContext ordenamiento(int i) {
			return getRuleContext(OrdenamientoContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(SqlEspParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(SqlEspParser.COMA, i);
		}
		public ListaOrdenamientoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaOrdenamiento; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitListaOrdenamiento(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaOrdenamientoContext listaOrdenamiento() throws RecognitionException {
		ListaOrdenamientoContext _localctx = new ListaOrdenamientoContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_listaOrdenamiento);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(241);
			ordenamiento();
			setState(246);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(242);
				match(COMA);
				setState(243);
				ordenamiento();
				}
				}
				setState(248);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OrdenamientoContext extends ParserRuleContext {
		public TerminalNode IDENTIFICADOR() { return getToken(SqlEspParser.IDENTIFICADOR, 0); }
		public TerminalNode ASCENDENTE() { return getToken(SqlEspParser.ASCENDENTE, 0); }
		public TerminalNode DESCENDENTE() { return getToken(SqlEspParser.DESCENDENTE, 0); }
		public OrdenamientoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ordenamiento; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitOrdenamiento(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OrdenamientoContext ordenamiento() throws RecognitionException {
		OrdenamientoContext _localctx = new OrdenamientoContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_ordenamiento);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(249);
			match(IDENTIFICADOR);
			setState(251);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASCENDENTE || _la==DESCENDENTE) {
				{
				setState(250);
				_la = _input.LA(1);
				if ( !(_la==ASCENDENTE || _la==DESCENDENTE) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LimitarClauseContext extends ParserRuleContext {
		public TerminalNode LIMITAR() { return getToken(SqlEspParser.LIMITAR, 0); }
		public List<TerminalNode> NUMERO() { return getTokens(SqlEspParser.NUMERO); }
		public TerminalNode NUMERO(int i) {
			return getToken(SqlEspParser.NUMERO, i);
		}
		public TerminalNode SALTAR() { return getToken(SqlEspParser.SALTAR, 0); }
		public LimitarClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_limitarClause; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitLimitarClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LimitarClauseContext limitarClause() throws RecognitionException {
		LimitarClauseContext _localctx = new LimitarClauseContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_limitarClause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(253);
			match(LIMITAR);
			setState(254);
			match(NUMERO);
			setState(257);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SALTAR) {
				{
				setState(255);
				match(SALTAR);
				setState(256);
				match(NUMERO);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InsercionContext extends ParserRuleContext {
		public TerminalNode INSERTAR() { return getToken(SqlEspParser.INSERTAR, 0); }
		public TerminalNode EN() { return getToken(SqlEspParser.EN, 0); }
		public TablaContext tabla() {
			return getRuleContext(TablaContext.class,0);
		}
		public TerminalNode VALORES() { return getToken(SqlEspParser.VALORES, 0); }
		public ListaValoresInsertContext listaValoresInsert() {
			return getRuleContext(ListaValoresInsertContext.class,0);
		}
		public TerminalNode PARIZQ() { return getToken(SqlEspParser.PARIZQ, 0); }
		public ListaColumnasContext listaColumnas() {
			return getRuleContext(ListaColumnasContext.class,0);
		}
		public TerminalNode PARDER() { return getToken(SqlEspParser.PARDER, 0); }
		public InsercionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_insercion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitInsercion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InsercionContext insercion() throws RecognitionException {
		InsercionContext _localctx = new InsercionContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_insercion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(259);
			match(INSERTAR);
			setState(260);
			match(EN);
			setState(261);
			tabla();
			setState(266);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PARIZQ) {
				{
				setState(262);
				match(PARIZQ);
				setState(263);
				listaColumnas();
				setState(264);
				match(PARDER);
				}
			}

			setState(268);
			match(VALORES);
			setState(269);
			listaValoresInsert();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListaColumnasContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFICADOR() { return getTokens(SqlEspParser.IDENTIFICADOR); }
		public TerminalNode IDENTIFICADOR(int i) {
			return getToken(SqlEspParser.IDENTIFICADOR, i);
		}
		public List<TerminalNode> COMA() { return getTokens(SqlEspParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(SqlEspParser.COMA, i);
		}
		public ListaColumnasContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaColumnas; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitListaColumnas(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaColumnasContext listaColumnas() throws RecognitionException {
		ListaColumnasContext _localctx = new ListaColumnasContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_listaColumnas);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(271);
			match(IDENTIFICADOR);
			setState(276);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(272);
				match(COMA);
				setState(273);
				match(IDENTIFICADOR);
				}
				}
				setState(278);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListaValoresInsertContext extends ParserRuleContext {
		public List<TerminalNode> PARIZQ() { return getTokens(SqlEspParser.PARIZQ); }
		public TerminalNode PARIZQ(int i) {
			return getToken(SqlEspParser.PARIZQ, i);
		}
		public List<ListaValoresIndividualesContext> listaValoresIndividuales() {
			return getRuleContexts(ListaValoresIndividualesContext.class);
		}
		public ListaValoresIndividualesContext listaValoresIndividuales(int i) {
			return getRuleContext(ListaValoresIndividualesContext.class,i);
		}
		public List<TerminalNode> PARDER() { return getTokens(SqlEspParser.PARDER); }
		public TerminalNode PARDER(int i) {
			return getToken(SqlEspParser.PARDER, i);
		}
		public List<TerminalNode> COMA() { return getTokens(SqlEspParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(SqlEspParser.COMA, i);
		}
		public ListaValoresInsertContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaValoresInsert; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitListaValoresInsert(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaValoresInsertContext listaValoresInsert() throws RecognitionException {
		ListaValoresInsertContext _localctx = new ListaValoresInsertContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_listaValoresInsert);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(279);
			match(PARIZQ);
			setState(280);
			listaValoresIndividuales();
			setState(281);
			match(PARDER);
			setState(289);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(282);
				match(COMA);
				setState(283);
				match(PARIZQ);
				setState(284);
				listaValoresIndividuales();
				setState(285);
				match(PARDER);
				}
				}
				setState(291);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListaValoresIndividualesContext extends ParserRuleContext {
		public List<ValorInsertContext> valorInsert() {
			return getRuleContexts(ValorInsertContext.class);
		}
		public ValorInsertContext valorInsert(int i) {
			return getRuleContext(ValorInsertContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(SqlEspParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(SqlEspParser.COMA, i);
		}
		public ListaValoresIndividualesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaValoresIndividuales; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitListaValoresIndividuales(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaValoresIndividualesContext listaValoresIndividuales() throws RecognitionException {
		ListaValoresIndividualesContext _localctx = new ListaValoresIndividualesContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_listaValoresIndividuales);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(292);
			valorInsert();
			setState(297);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(293);
				match(COMA);
				setState(294);
				valorInsert();
				}
				}
				setState(299);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValorInsertContext extends ParserRuleContext {
		public TerminalNode NUMERO() { return getToken(SqlEspParser.NUMERO, 0); }
		public TerminalNode STRING() { return getToken(SqlEspParser.STRING, 0); }
		public TerminalNode STRING_SIMPLE() { return getToken(SqlEspParser.STRING_SIMPLE, 0); }
		public TerminalNode NUMERO_HEX() { return getToken(SqlEspParser.NUMERO_HEX, 0); }
		public TerminalNode NULO() { return getToken(SqlEspParser.NULO, 0); }
		public TerminalNode VERDADERO() { return getToken(SqlEspParser.VERDADERO, 0); }
		public TerminalNode FALSO() { return getToken(SqlEspParser.FALSO, 0); }
		public ValorInsertContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valorInsert; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitValorInsert(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValorInsertContext valorInsert() throws RecognitionException {
		ValorInsertContext _localctx = new ValorInsertContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_valorInsert);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(300);
			_la = _input.LA(1);
			if ( !(((((_la - 48)) & ~0x3f) == 0 && ((1L << (_la - 48)) & -1729171150677737471L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ActualizacionContext extends ParserRuleContext {
		public TerminalNode ACTUALIZAR() { return getToken(SqlEspParser.ACTUALIZAR, 0); }
		public TablaContext tabla() {
			return getRuleContext(TablaContext.class,0);
		}
		public TerminalNode ASIGNAR() { return getToken(SqlEspParser.ASIGNAR, 0); }
		public ListaAsignacionesContext listaAsignaciones() {
			return getRuleContext(ListaAsignacionesContext.class,0);
		}
		public DondeClauseContext dondeClause() {
			return getRuleContext(DondeClauseContext.class,0);
		}
		public ActualizacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_actualizacion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitActualizacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ActualizacionContext actualizacion() throws RecognitionException {
		ActualizacionContext _localctx = new ActualizacionContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_actualizacion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(302);
			match(ACTUALIZAR);
			setState(303);
			tabla();
			setState(304);
			match(ASIGNAR);
			setState(305);
			listaAsignaciones();
			setState(307);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DONDE) {
				{
				setState(306);
				dondeClause();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListaAsignacionesContext extends ParserRuleContext {
		public List<AsignacionContext> asignacion() {
			return getRuleContexts(AsignacionContext.class);
		}
		public AsignacionContext asignacion(int i) {
			return getRuleContext(AsignacionContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(SqlEspParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(SqlEspParser.COMA, i);
		}
		public ListaAsignacionesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaAsignaciones; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitListaAsignaciones(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaAsignacionesContext listaAsignaciones() throws RecognitionException {
		ListaAsignacionesContext _localctx = new ListaAsignacionesContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_listaAsignaciones);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(309);
			asignacion();
			setState(314);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(310);
				match(COMA);
				setState(311);
				asignacion();
				}
				}
				setState(316);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AsignacionContext extends ParserRuleContext {
		public TerminalNode IDENTIFICADOR() { return getToken(SqlEspParser.IDENTIFICADOR, 0); }
		public TerminalNode IGUAL() { return getToken(SqlEspParser.IGUAL, 0); }
		public ValorContext valor() {
			return getRuleContext(ValorContext.class,0);
		}
		public AsignacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_asignacion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitAsignacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AsignacionContext asignacion() throws RecognitionException {
		AsignacionContext _localctx = new AsignacionContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_asignacion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(317);
			match(IDENTIFICADOR);
			setState(318);
			match(IGUAL);
			setState(319);
			valor();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EliminacionContext extends ParserRuleContext {
		public TerminalNode ELIMINAR() { return getToken(SqlEspParser.ELIMINAR, 0); }
		public TerminalNode DE() { return getToken(SqlEspParser.DE, 0); }
		public TablaContext tabla() {
			return getRuleContext(TablaContext.class,0);
		}
		public DondeClauseContext dondeClause() {
			return getRuleContext(DondeClauseContext.class,0);
		}
		public EliminacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_eliminacion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitEliminacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EliminacionContext eliminacion() throws RecognitionException {
		EliminacionContext _localctx = new EliminacionContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_eliminacion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(321);
			match(ELIMINAR);
			setState(322);
			match(DE);
			setState(323);
			tabla();
			setState(325);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DONDE) {
				{
				setState(324);
				dondeClause();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CreacionContext extends ParserRuleContext {
		public TerminalNode CREAR() { return getToken(SqlEspParser.CREAR, 0); }
		public TerminalNode TABLA() { return getToken(SqlEspParser.TABLA, 0); }
		public TablaContext tabla() {
			return getRuleContext(TablaContext.class,0);
		}
		public TerminalNode PARIZQ() { return getToken(SqlEspParser.PARIZQ, 0); }
		public ListaColumnasDefinicionContext listaColumnasDefinicion() {
			return getRuleContext(ListaColumnasDefinicionContext.class,0);
		}
		public TerminalNode PARDER() { return getToken(SqlEspParser.PARDER, 0); }
		public CreacionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_creacion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitCreacion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CreacionContext creacion() throws RecognitionException {
		CreacionContext _localctx = new CreacionContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_creacion);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(327);
			match(CREAR);
			setState(328);
			match(TABLA);
			setState(329);
			tabla();
			setState(330);
			match(PARIZQ);
			setState(331);
			listaColumnasDefinicion();
			setState(332);
			match(PARDER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ListaColumnasDefinicionContext extends ParserRuleContext {
		public List<DefinicionColumnaContext> definicionColumna() {
			return getRuleContexts(DefinicionColumnaContext.class);
		}
		public DefinicionColumnaContext definicionColumna(int i) {
			return getRuleContext(DefinicionColumnaContext.class,i);
		}
		public List<TerminalNode> COMA() { return getTokens(SqlEspParser.COMA); }
		public TerminalNode COMA(int i) {
			return getToken(SqlEspParser.COMA, i);
		}
		public ListaColumnasDefinicionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_listaColumnasDefinicion; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitListaColumnasDefinicion(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ListaColumnasDefinicionContext listaColumnasDefinicion() throws RecognitionException {
		ListaColumnasDefinicionContext _localctx = new ListaColumnasDefinicionContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_listaColumnasDefinicion);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(334);
			definicionColumna();
			setState(339);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMA) {
				{
				{
				setState(335);
				match(COMA);
				setState(336);
				definicionColumna();
				}
				}
				setState(341);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DefinicionColumnaContext extends ParserRuleContext {
		public TerminalNode IDENTIFICADOR() { return getToken(SqlEspParser.IDENTIFICADOR, 0); }
		public TipoDataContext tipoData() {
			return getRuleContext(TipoDataContext.class,0);
		}
		public List<RestriccionesCampoContext> restriccionesCampo() {
			return getRuleContexts(RestriccionesCampoContext.class);
		}
		public RestriccionesCampoContext restriccionesCampo(int i) {
			return getRuleContext(RestriccionesCampoContext.class,i);
		}
		public DefinicionColumnaContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_definicionColumna; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitDefinicionColumna(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DefinicionColumnaContext definicionColumna() throws RecognitionException {
		DefinicionColumnaContext _localctx = new DefinicionColumnaContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_definicionColumna);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(342);
			match(IDENTIFICADOR);
			setState(343);
			tipoData();
			setState(347);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 33)) & ~0x3f) == 0 && ((1L << (_la - 33)) & 1970324836974593L) != 0)) {
				{
				{
				setState(344);
				restriccionesCampo();
				}
				}
				setState(349);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TipoDataContext extends ParserRuleContext {
		public TerminalNode ENTERO() { return getToken(SqlEspParser.ENTERO, 0); }
		public TerminalNode GRANDE() { return getToken(SqlEspParser.GRANDE, 0); }
		public TerminalNode PEQUENO() { return getToken(SqlEspParser.PEQUENO, 0); }
		public TerminalNode MEDIANO() { return getToken(SqlEspParser.MEDIANO, 0); }
		public TerminalNode DECIMAL() { return getToken(SqlEspParser.DECIMAL, 0); }
		public TerminalNode FLOTANTE() { return getToken(SqlEspParser.FLOTANTE, 0); }
		public TerminalNode DOBLE() { return getToken(SqlEspParser.DOBLE, 0); }
		public TerminalNode DINERO() { return getToken(SqlEspParser.DINERO, 0); }
		public TerminalNode TEXTO() { return getToken(SqlEspParser.TEXTO, 0); }
		public TerminalNode CARACTER() { return getToken(SqlEspParser.CARACTER, 0); }
		public TerminalNode LARGO() { return getToken(SqlEspParser.LARGO, 0); }
		public TerminalNode FECHA() { return getToken(SqlEspParser.FECHA, 0); }
		public TerminalNode HORA() { return getToken(SqlEspParser.HORA, 0); }
		public TerminalNode MARCA_TIEMPO() { return getToken(SqlEspParser.MARCA_TIEMPO, 0); }
		public TerminalNode DATETIME() { return getToken(SqlEspParser.DATETIME, 0); }
		public TerminalNode BOOLEANO() { return getToken(SqlEspParser.BOOLEANO, 0); }
		public TerminalNode JSON() { return getToken(SqlEspParser.JSON, 0); }
		public TerminalNode UUID() { return getToken(SqlEspParser.UUID, 0); }
		public TerminalNode BINARIO() { return getToken(SqlEspParser.BINARIO, 0); }
		public TipoDataContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tipoData; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitTipoData(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TipoDataContext tipoData() throws RecognitionException {
		TipoDataContext _localctx = new TipoDataContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_tipoData);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(350);
			_la = _input.LA(1);
			if ( !(((((_la - 61)) & ~0x3f) == 0 && ((1L << (_la - 61)) & 524287L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RestriccionesCampoContext extends ParserRuleContext {
		public TerminalNode NO() { return getToken(SqlEspParser.NO, 0); }
		public TerminalNode NULO() { return getToken(SqlEspParser.NULO, 0); }
		public TerminalNode UNICO() { return getToken(SqlEspParser.UNICO, 0); }
		public TerminalNode CLAVE_PRIMARIA() { return getToken(SqlEspParser.CLAVE_PRIMARIA, 0); }
		public TerminalNode CLAVE_EXTRANJERA() { return getToken(SqlEspParser.CLAVE_EXTRANJERA, 0); }
		public RestriccionesCampoContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_restriccionesCampo; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitRestriccionesCampo(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RestriccionesCampoContext restriccionesCampo() throws RecognitionException {
		RestriccionesCampoContext _localctx = new RestriccionesCampoContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_restriccionesCampo);
		try {
			setState(357);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NO:
				enterOuterAlt(_localctx, 1);
				{
				setState(352);
				match(NO);
				setState(353);
				match(NULO);
				}
				break;
			case UNICO:
				enterOuterAlt(_localctx, 2);
				{
				setState(354);
				match(UNICO);
				}
				break;
			case CLAVE_PRIMARIA:
				enterOuterAlt(_localctx, 3);
				{
				setState(355);
				match(CLAVE_PRIMARIA);
				}
				break;
			case CLAVE_EXTRANJERA:
				enterOuterAlt(_localctx, 4);
				{
				setState(356);
				match(CLAVE_EXTRANJERA);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MostrarStmtContext extends ParserRuleContext {
		public TerminalNode MOSTRAR() { return getToken(SqlEspParser.MOSTRAR, 0); }
		public TerminalNode TABLA() { return getToken(SqlEspParser.TABLA, 0); }
		public TablaContext tabla() {
			return getRuleContext(TablaContext.class,0);
		}
		public MostrarStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_mostrarStmt; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SqlEspParserVisitor ) return ((SqlEspParserVisitor<? extends T>)visitor).visitMostrarStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MostrarStmtContext mostrarStmt() throws RecognitionException {
		MostrarStmtContext _localctx = new MostrarStmtContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_mostrarStmt);
		try {
			setState(364);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,33,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(359);
				match(MOSTRAR);
				setState(360);
				match(TABLA);
				setState(361);
				tabla();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(362);
				match(MOSTRAR);
				setState(363);
				tabla();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001u\u016f\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0001\u0000\u0005\u0000N\b\u0000"+
		"\n\u0000\f\u0000Q\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001[\b\u0001"+
		"\u0001\u0002\u0001\u0002\u0003\u0002_\b\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0005\u0002e\b\u0002\n\u0002\f\u0002h\t\u0002"+
		"\u0001\u0002\u0003\u0002k\b\u0002\u0001\u0002\u0003\u0002n\b\u0002\u0001"+
		"\u0002\u0003\u0002q\b\u0002\u0001\u0002\u0003\u0002t\b\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0005\u0003y\b\u0003\n\u0003\f\u0003|\t\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u0082\b\u0004"+
		"\u0001\u0004\u0003\u0004\u0085\b\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006"+
		"\u008f\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0003\u0007\u0097\b\u0007\u0001\b\u0001\b\u0001\b\u0001\t"+
		"\u0001\t\u0001\n\u0001\n\u0001\n\u0005\n\u00a1\b\n\n\n\f\n\u00a4\t\n\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u00a9\b\u000b\n\u000b\f\u000b"+
		"\u00ac\t\u000b\u0001\f\u0003\f\u00af\b\f\u0001\f\u0001\f\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0003\r\u00d1\b\r\u0001\u000e\u0001\u000e\u0001\u000f\u0001"+
		"\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0005\u0010\u00da\b\u0010\n"+
		"\u0010\f\u0010\u00dd\t\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0003\u0011\u00e4\b\u0011\u0001\u0012\u0001\u0012\u0001"+
		"\u0012\u0005\u0012\u00e9\b\u0012\n\u0012\f\u0012\u00ec\t\u0012\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0005\u0014\u00f5\b\u0014\n\u0014\f\u0014\u00f8\t\u0014\u0001\u0015\u0001"+
		"\u0015\u0003\u0015\u00fc\b\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0016\u0003\u0016\u0102\b\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0003\u0017\u010b\b\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0005"+
		"\u0018\u0113\b\u0018\n\u0018\f\u0018\u0116\t\u0018\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0005\u0019\u0120\b\u0019\n\u0019\f\u0019\u0123\t\u0019\u0001\u001a\u0001"+
		"\u001a\u0001\u001a\u0005\u001a\u0128\b\u001a\n\u001a\f\u001a\u012b\t\u001a"+
		"\u0001\u001b\u0001\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0003\u001c\u0134\b\u001c\u0001\u001d\u0001\u001d\u0001\u001d"+
		"\u0005\u001d\u0139\b\u001d\n\u001d\f\u001d\u013c\t\u001d\u0001\u001e\u0001"+
		"\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0003\u001f\u0146\b\u001f\u0001 \u0001 \u0001 \u0001 \u0001 \u0001"+
		" \u0001 \u0001!\u0001!\u0001!\u0005!\u0152\b!\n!\f!\u0155\t!\u0001\"\u0001"+
		"\"\u0001\"\u0005\"\u015a\b\"\n\"\f\"\u015d\t\"\u0001#\u0001#\u0001$\u0001"+
		"$\u0001$\u0001$\u0001$\u0003$\u0166\b$\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0003%\u016d\b%\u0001%\u0000\u0000&\u0000\u0002\u0004\u0006\b\n\f\u000e"+
		"\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDF"+
		"HJ\u0000\b\u0001\u00002<\u0001\u0000\u0019\u001e\u0001\u0000no\u0001\u0000"+
		"\"\'\u0005\u000000^_kkmorr\u0001\u0000\u0015\u0016\u0004\u000000^_kkm"+
		"o\u0001\u0000=O\u0176\u0000O\u0001\u0000\u0000\u0000\u0002Z\u0001\u0000"+
		"\u0000\u0000\u0004\\\u0001\u0000\u0000\u0000\u0006u\u0001\u0000\u0000"+
		"\u0000\b\u0084\u0001\u0000\u0000\u0000\n\u0086\u0001\u0000\u0000\u0000"+
		"\f\u008b\u0001\u0000\u0000\u0000\u000e\u0090\u0001\u0000\u0000\u0000\u0010"+
		"\u0098\u0001\u0000\u0000\u0000\u0012\u009b\u0001\u0000\u0000\u0000\u0014"+
		"\u009d\u0001\u0000\u0000\u0000\u0016\u00a5\u0001\u0000\u0000\u0000\u0018"+
		"\u00ae\u0001\u0000\u0000\u0000\u001a\u00d0\u0001\u0000\u0000\u0000\u001c"+
		"\u00d2\u0001\u0000\u0000\u0000\u001e\u00d4\u0001\u0000\u0000\u0000 \u00d6"+
		"\u0001\u0000\u0000\u0000\"\u00de\u0001\u0000\u0000\u0000$\u00e5\u0001"+
		"\u0000\u0000\u0000&\u00ed\u0001\u0000\u0000\u0000(\u00f1\u0001\u0000\u0000"+
		"\u0000*\u00f9\u0001\u0000\u0000\u0000,\u00fd\u0001\u0000\u0000\u0000."+
		"\u0103\u0001\u0000\u0000\u00000\u010f\u0001\u0000\u0000\u00002\u0117\u0001"+
		"\u0000\u0000\u00004\u0124\u0001\u0000\u0000\u00006\u012c\u0001\u0000\u0000"+
		"\u00008\u012e\u0001\u0000\u0000\u0000:\u0135\u0001\u0000\u0000\u0000<"+
		"\u013d\u0001\u0000\u0000\u0000>\u0141\u0001\u0000\u0000\u0000@\u0147\u0001"+
		"\u0000\u0000\u0000B\u014e\u0001\u0000\u0000\u0000D\u0156\u0001\u0000\u0000"+
		"\u0000F\u015e\u0001\u0000\u0000\u0000H\u0165\u0001\u0000\u0000\u0000J"+
		"\u016c\u0001\u0000\u0000\u0000LN\u0003\u0002\u0001\u0000ML\u0001\u0000"+
		"\u0000\u0000NQ\u0001\u0000\u0000\u0000OM\u0001\u0000\u0000\u0000OP\u0001"+
		"\u0000\u0000\u0000PR\u0001\u0000\u0000\u0000QO\u0001\u0000\u0000\u0000"+
		"RS\u0005\u0000\u0000\u0001S\u0001\u0001\u0000\u0000\u0000T[\u0003\u0004"+
		"\u0002\u0000U[\u0003.\u0017\u0000V[\u00038\u001c\u0000W[\u0003>\u001f"+
		"\u0000X[\u0003@ \u0000Y[\u0003J%\u0000ZT\u0001\u0000\u0000\u0000ZU\u0001"+
		"\u0000\u0000\u0000ZV\u0001\u0000\u0000\u0000ZW\u0001\u0000\u0000\u0000"+
		"ZX\u0001\u0000\u0000\u0000ZY\u0001\u0000\u0000\u0000[\u0003\u0001\u0000"+
		"\u0000\u0000\\^\u0005\u0001\u0000\u0000]_\u0005\u0010\u0000\u0000^]\u0001"+
		"\u0000\u0000\u0000^_\u0001\u0000\u0000\u0000_`\u0001\u0000\u0000\u0000"+
		"`a\u0003\u0006\u0003\u0000ab\u0005\u000b\u0000\u0000bf\u0003\f\u0006\u0000"+
		"ce\u0003\u000e\u0007\u0000dc\u0001\u0000\u0000\u0000eh\u0001\u0000\u0000"+
		"\u0000fd\u0001\u0000\u0000\u0000fg\u0001\u0000\u0000\u0000gj\u0001\u0000"+
		"\u0000\u0000hf\u0001\u0000\u0000\u0000ik\u0003\u0010\b\u0000ji\u0001\u0000"+
		"\u0000\u0000jk\u0001\u0000\u0000\u0000km\u0001\u0000\u0000\u0000ln\u0003"+
		"\"\u0011\u0000ml\u0001\u0000\u0000\u0000mn\u0001\u0000\u0000\u0000np\u0001"+
		"\u0000\u0000\u0000oq\u0003&\u0013\u0000po\u0001\u0000\u0000\u0000pq\u0001"+
		"\u0000\u0000\u0000qs\u0001\u0000\u0000\u0000rt\u0003,\u0016\u0000sr\u0001"+
		"\u0000\u0000\u0000st\u0001\u0000\u0000\u0000t\u0005\u0001\u0000\u0000"+
		"\u0000uz\u0003\b\u0004\u0000vw\u0005`\u0000\u0000wy\u0003\b\u0004\u0000"+
		"xv\u0001\u0000\u0000\u0000y|\u0001\u0000\u0000\u0000zx\u0001\u0000\u0000"+
		"\u0000z{\u0001\u0000\u0000\u0000{\u0007\u0001\u0000\u0000\u0000|z\u0001"+
		"\u0000\u0000\u0000}\u0085\u0005*\u0000\u0000~\u0081\u0005r\u0000\u0000"+
		"\u007f\u0080\u0005V\u0000\u0000\u0080\u0082\u0005r\u0000\u0000\u0081\u007f"+
		"\u0001\u0000\u0000\u0000\u0081\u0082\u0001\u0000\u0000\u0000\u0082\u0085"+
		"\u0001\u0000\u0000\u0000\u0083\u0085\u0003\n\u0005\u0000\u0084}\u0001"+
		"\u0000\u0000\u0000\u0084~\u0001\u0000\u0000\u0000\u0084\u0083\u0001\u0000"+
		"\u0000\u0000\u0085\t\u0001\u0000\u0000\u0000\u0086\u0087\u0007\u0000\u0000"+
		"\u0000\u0087\u0088\u0005b\u0000\u0000\u0088\u0089\u0005r\u0000\u0000\u0089"+
		"\u008a\u0005c\u0000\u0000\u008a\u000b\u0001\u0000\u0000\u0000\u008b\u008e"+
		"\u0005r\u0000\u0000\u008c\u008d\u0005V\u0000\u0000\u008d\u008f\u0005r"+
		"\u0000\u0000\u008e\u008c\u0001\u0000\u0000\u0000\u008e\u008f\u0001\u0000"+
		"\u0000\u0000\u008f\r\u0001\u0000\u0000\u0000\u0090\u0091\u0007\u0001\u0000"+
		"\u0000\u0091\u0096\u0003\f\u0006\u0000\u0092\u0093\u0005/\u0000\u0000"+
		"\u0093\u0094\u0005r\u0000\u0000\u0094\u0095\u0005\"\u0000\u0000\u0095"+
		"\u0097\u0005r\u0000\u0000\u0096\u0092\u0001\u0000\u0000\u0000\u0096\u0097"+
		"\u0001\u0000\u0000\u0000\u0097\u000f\u0001\u0000\u0000\u0000\u0098\u0099"+
		"\u0005\f\u0000\u0000\u0099\u009a\u0003\u0012\t\u0000\u009a\u0011\u0001"+
		"\u0000\u0000\u0000\u009b\u009c\u0003\u0014\n\u0000\u009c\u0013\u0001\u0000"+
		"\u0000\u0000\u009d\u00a2\u0003\u0016\u000b\u0000\u009e\u009f\u0005 \u0000"+
		"\u0000\u009f\u00a1\u0003\u0016\u000b\u0000\u00a0\u009e\u0001\u0000\u0000"+
		"\u0000\u00a1\u00a4\u0001\u0000\u0000\u0000\u00a2\u00a0\u0001\u0000\u0000"+
		"\u0000\u00a2\u00a3\u0001\u0000\u0000\u0000\u00a3\u0015\u0001\u0000\u0000"+
		"\u0000\u00a4\u00a2\u0001\u0000\u0000\u0000\u00a5\u00aa\u0003\u0018\f\u0000"+
		"\u00a6\u00a7\u0005\u001f\u0000\u0000\u00a7\u00a9\u0003\u0018\f\u0000\u00a8"+
		"\u00a6\u0001\u0000\u0000\u0000\u00a9\u00ac\u0001\u0000\u0000\u0000\u00aa"+
		"\u00a8\u0001\u0000\u0000\u0000\u00aa\u00ab\u0001\u0000\u0000\u0000\u00ab"+
		"\u0017\u0001\u0000\u0000\u0000\u00ac\u00aa\u0001\u0000\u0000\u0000\u00ad"+
		"\u00af\u0005!\u0000\u0000\u00ae\u00ad\u0001\u0000\u0000\u0000\u00ae\u00af"+
		"\u0001\u0000\u0000\u0000\u00af\u00b0\u0001\u0000\u0000\u0000\u00b0\u00b1"+
		"\u0003\u001a\r\u0000\u00b1\u0019\u0001\u0000\u0000\u0000\u00b2\u00b3\u0005"+
		"r\u0000\u0000\u00b3\u00b4\u0003\u001c\u000e\u0000\u00b4\u00b5\u0003\u001e"+
		"\u000f\u0000\u00b5\u00d1\u0001\u0000\u0000\u0000\u00b6\u00b7\u0005r\u0000"+
		"\u0000\u00b7\u00b8\u0005-\u0000\u0000\u00b8\u00b9\u0003\u001e\u000f\u0000"+
		"\u00b9\u00ba\u0005\u001f\u0000\u0000\u00ba\u00bb\u0003\u001e\u000f\u0000"+
		"\u00bb\u00d1\u0001\u0000\u0000\u0000\u00bc\u00bd\u0005r\u0000\u0000\u00bd"+
		"\u00be\u0005\r\u0000\u0000\u00be\u00bf\u0005b\u0000\u0000\u00bf\u00c0"+
		"\u0003 \u0010\u0000\u00c0\u00c1\u0005c\u0000\u0000\u00c1\u00d1\u0001\u0000"+
		"\u0000\u0000\u00c2\u00c3\u0005r\u0000\u0000\u00c3\u00c4\u0005.\u0000\u0000"+
		"\u00c4\u00d1\u0007\u0002\u0000\u0000\u00c5\u00c6\u0005r\u0000\u0000\u00c6"+
		"\u00c7\u0005/\u0000\u0000\u00c7\u00d1\u00050\u0000\u0000\u00c8\u00c9\u0005"+
		"r\u0000\u0000\u00c9\u00ca\u0005!\u0000\u0000\u00ca\u00cb\u0005/\u0000"+
		"\u0000\u00cb\u00d1\u00050\u0000\u0000\u00cc\u00cd\u0005b\u0000\u0000\u00cd"+
		"\u00ce\u0003\u0012\t\u0000\u00ce\u00cf\u0005c\u0000\u0000\u00cf\u00d1"+
		"\u0001\u0000\u0000\u0000\u00d0\u00b2\u0001\u0000\u0000\u0000\u00d0\u00b6"+
		"\u0001\u0000\u0000\u0000\u00d0\u00bc\u0001\u0000\u0000\u0000\u00d0\u00c2"+
		"\u0001\u0000\u0000\u0000\u00d0\u00c5\u0001\u0000\u0000\u0000\u00d0\u00c8"+
		"\u0001\u0000\u0000\u0000\u00d0\u00cc\u0001\u0000\u0000\u0000\u00d1\u001b"+
		"\u0001\u0000\u0000\u0000\u00d2\u00d3\u0007\u0003\u0000\u0000\u00d3\u001d"+
		"\u0001\u0000\u0000\u0000\u00d4\u00d5\u0007\u0004\u0000\u0000\u00d5\u001f"+
		"\u0001\u0000\u0000\u0000\u00d6\u00db\u0003\u001e\u000f\u0000\u00d7\u00d8"+
		"\u0005`\u0000\u0000\u00d8\u00da\u0003\u001e\u000f\u0000\u00d9\u00d7\u0001"+
		"\u0000\u0000\u0000\u00da\u00dd\u0001\u0000\u0000\u0000\u00db\u00d9\u0001"+
		"\u0000\u0000\u0000\u00db\u00dc\u0001\u0000\u0000\u0000\u00dc!\u0001\u0000"+
		"\u0000\u0000\u00dd\u00db\u0001\u0000\u0000\u0000\u00de\u00df\u0005\u0011"+
		"\u0000\u0000\u00df\u00e0\u0005\u0012\u0000\u0000\u00e0\u00e3\u0003$\u0012"+
		"\u0000\u00e1\u00e2\u0005\u0013\u0000\u0000\u00e2\u00e4\u0003\u0012\t\u0000"+
		"\u00e3\u00e1\u0001\u0000\u0000\u0000\u00e3\u00e4\u0001\u0000\u0000\u0000"+
		"\u00e4#\u0001\u0000\u0000\u0000\u00e5\u00ea\u0005r\u0000\u0000\u00e6\u00e7"+
		"\u0005`\u0000\u0000\u00e7\u00e9\u0005r\u0000\u0000\u00e8\u00e6\u0001\u0000"+
		"\u0000\u0000\u00e9\u00ec\u0001\u0000\u0000\u0000\u00ea\u00e8\u0001\u0000"+
		"\u0000\u0000\u00ea\u00eb\u0001\u0000\u0000\u0000\u00eb%\u0001\u0000\u0000"+
		"\u0000\u00ec\u00ea\u0001\u0000\u0000\u0000\u00ed\u00ee\u0005\u0014\u0000"+
		"\u0000\u00ee\u00ef\u0005\u0012\u0000\u0000\u00ef\u00f0\u0003(\u0014\u0000"+
		"\u00f0\'\u0001\u0000\u0000\u0000\u00f1\u00f6\u0003*\u0015\u0000\u00f2"+
		"\u00f3\u0005`\u0000\u0000\u00f3\u00f5\u0003*\u0015\u0000\u00f4\u00f2\u0001"+
		"\u0000\u0000\u0000\u00f5\u00f8\u0001\u0000\u0000\u0000\u00f6\u00f4\u0001"+
		"\u0000\u0000\u0000\u00f6\u00f7\u0001\u0000\u0000\u0000\u00f7)\u0001\u0000"+
		"\u0000\u0000\u00f8\u00f6\u0001\u0000\u0000\u0000\u00f9\u00fb\u0005r\u0000"+
		"\u0000\u00fa\u00fc\u0007\u0005\u0000\u0000\u00fb\u00fa\u0001\u0000\u0000"+
		"\u0000\u00fb\u00fc\u0001\u0000\u0000\u0000\u00fc+\u0001\u0000\u0000\u0000"+
		"\u00fd\u00fe\u0005\u0017\u0000\u0000\u00fe\u0101\u0005m\u0000\u0000\u00ff"+
		"\u0100\u0005\u0018\u0000\u0000\u0100\u0102\u0005m\u0000\u0000\u0101\u00ff"+
		"\u0001\u0000\u0000\u0000\u0101\u0102\u0001\u0000\u0000\u0000\u0102-\u0001"+
		"\u0000\u0000\u0000\u0103\u0104\u0005\u0002\u0000\u0000\u0104\u0105\u0005"+
		"\r\u0000\u0000\u0105\u010a\u0003\f\u0006\u0000\u0106\u0107\u0005b\u0000"+
		"\u0000\u0107\u0108\u00030\u0018\u0000\u0108\u0109\u0005c\u0000\u0000\u0109"+
		"\u010b\u0001\u0000\u0000\u0000\u010a\u0106\u0001\u0000\u0000\u0000\u010a"+
		"\u010b\u0001\u0000\u0000\u0000\u010b\u010c\u0001\u0000\u0000\u0000\u010c"+
		"\u010d\u0005\u000e\u0000\u0000\u010d\u010e\u00032\u0019\u0000\u010e/\u0001"+
		"\u0000\u0000\u0000\u010f\u0114\u0005r\u0000\u0000\u0110\u0111\u0005`\u0000"+
		"\u0000\u0111\u0113\u0005r\u0000\u0000\u0112\u0110\u0001\u0000\u0000\u0000"+
		"\u0113\u0116\u0001\u0000\u0000\u0000\u0114\u0112\u0001\u0000\u0000\u0000"+
		"\u0114\u0115\u0001\u0000\u0000\u0000\u01151\u0001\u0000\u0000\u0000\u0116"+
		"\u0114\u0001\u0000\u0000\u0000\u0117\u0118\u0005b\u0000\u0000\u0118\u0119"+
		"\u00034\u001a\u0000\u0119\u0121\u0005c\u0000\u0000\u011a\u011b\u0005`"+
		"\u0000\u0000\u011b\u011c\u0005b\u0000\u0000\u011c\u011d\u00034\u001a\u0000"+
		"\u011d\u011e\u0005c\u0000\u0000\u011e\u0120\u0001\u0000\u0000\u0000\u011f"+
		"\u011a\u0001\u0000\u0000\u0000\u0120\u0123\u0001\u0000\u0000\u0000\u0121"+
		"\u011f\u0001\u0000\u0000\u0000\u0121\u0122\u0001\u0000\u0000\u0000\u0122"+
		"3\u0001\u0000\u0000\u0000\u0123\u0121\u0001\u0000\u0000\u0000\u0124\u0129"+
		"\u00036\u001b\u0000\u0125\u0126\u0005`\u0000\u0000\u0126\u0128\u00036"+
		"\u001b\u0000\u0127\u0125\u0001\u0000\u0000\u0000\u0128\u012b\u0001\u0000"+
		"\u0000\u0000\u0129\u0127\u0001\u0000\u0000\u0000\u0129\u012a\u0001\u0000"+
		"\u0000\u0000\u012a5\u0001\u0000\u0000\u0000\u012b\u0129\u0001\u0000\u0000"+
		"\u0000\u012c\u012d\u0007\u0006\u0000\u0000\u012d7\u0001\u0000\u0000\u0000"+
		"\u012e\u012f\u0005\u0003\u0000\u0000\u012f\u0130\u0003\f\u0006\u0000\u0130"+
		"\u0131\u0005\u000f\u0000\u0000\u0131\u0133\u0003:\u001d\u0000\u0132\u0134"+
		"\u0003\u0010\b\u0000\u0133\u0132\u0001\u0000\u0000\u0000\u0133\u0134\u0001"+
		"\u0000\u0000\u0000\u01349\u0001\u0000\u0000\u0000\u0135\u013a\u0003<\u001e"+
		"\u0000\u0136\u0137\u0005`\u0000\u0000\u0137\u0139\u0003<\u001e\u0000\u0138"+
		"\u0136\u0001\u0000\u0000\u0000\u0139\u013c\u0001\u0000\u0000\u0000\u013a"+
		"\u0138\u0001\u0000\u0000\u0000\u013a\u013b\u0001\u0000\u0000\u0000\u013b"+
		";\u0001\u0000\u0000\u0000\u013c\u013a\u0001\u0000\u0000\u0000\u013d\u013e"+
		"\u0005r\u0000\u0000\u013e\u013f\u0005\"\u0000\u0000\u013f\u0140\u0003"+
		"\u001e\u000f\u0000\u0140=\u0001\u0000\u0000\u0000\u0141\u0142\u0005\u0004"+
		"\u0000\u0000\u0142\u0143\u0005\u000b\u0000\u0000\u0143\u0145\u0003\f\u0006"+
		"\u0000\u0144\u0146\u0003\u0010\b\u0000\u0145\u0144\u0001\u0000\u0000\u0000"+
		"\u0145\u0146\u0001\u0000\u0000\u0000\u0146?\u0001\u0000\u0000\u0000\u0147"+
		"\u0148\u0005\u0005\u0000\u0000\u0148\u0149\u0005\u0006\u0000\u0000\u0149"+
		"\u014a\u0003\f\u0006\u0000\u014a\u014b\u0005b\u0000\u0000\u014b\u014c"+
		"\u0003B!\u0000\u014c\u014d\u0005c\u0000\u0000\u014dA\u0001\u0000\u0000"+
		"\u0000\u014e\u0153\u0003D\"\u0000\u014f\u0150\u0005`\u0000\u0000\u0150"+
		"\u0152\u0003D\"\u0000\u0151\u014f\u0001\u0000\u0000\u0000\u0152\u0155"+
		"\u0001\u0000\u0000\u0000\u0153\u0151\u0001\u0000\u0000\u0000\u0153\u0154"+
		"\u0001\u0000\u0000\u0000\u0154C\u0001\u0000\u0000\u0000\u0155\u0153\u0001"+
		"\u0000\u0000\u0000\u0156\u0157\u0005r\u0000\u0000\u0157\u015b\u0003F#"+
		"\u0000\u0158\u015a\u0003H$\u0000\u0159\u0158\u0001\u0000\u0000\u0000\u015a"+
		"\u015d\u0001\u0000\u0000\u0000\u015b\u0159\u0001\u0000\u0000\u0000\u015b"+
		"\u015c\u0001\u0000\u0000\u0000\u015cE\u0001\u0000\u0000\u0000\u015d\u015b"+
		"\u0001\u0000\u0000\u0000\u015e\u015f\u0007\u0007\u0000\u0000\u015fG\u0001"+
		"\u0000\u0000\u0000\u0160\u0161\u0005!\u0000\u0000\u0161\u0166\u00050\u0000"+
		"\u0000\u0162\u0166\u0005S\u0000\u0000\u0163\u0166\u0005Q\u0000\u0000\u0164"+
		"\u0166\u0005R\u0000\u0000\u0165\u0160\u0001\u0000\u0000\u0000\u0165\u0162"+
		"\u0001\u0000\u0000\u0000\u0165\u0163\u0001\u0000\u0000\u0000\u0165\u0164"+
		"\u0001\u0000\u0000\u0000\u0166I\u0001\u0000\u0000\u0000\u0167\u0168\u0005"+
		"T\u0000\u0000\u0168\u0169\u0005\u0006\u0000\u0000\u0169\u016d\u0003\f"+
		"\u0006\u0000\u016a\u016b\u0005T\u0000\u0000\u016b\u016d\u0003\f\u0006"+
		"\u0000\u016c\u0167\u0001\u0000\u0000\u0000\u016c\u016a\u0001\u0000\u0000"+
		"\u0000\u016dK\u0001\u0000\u0000\u0000\"OZ^fjmpsz\u0081\u0084\u008e\u0096"+
		"\u00a2\u00aa\u00ae\u00d0\u00db\u00e3\u00ea\u00f6\u00fb\u0101\u010a\u0114"+
		"\u0121\u0129\u0133\u013a\u0145\u0153\u015b\u0165\u016c";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}
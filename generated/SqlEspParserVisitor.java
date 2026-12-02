// Generated from SqlEspParser.g4 by ANTLR 4.13.0
package generated;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link SqlEspParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface SqlEspParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#programa}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrograma(SqlEspParser.ProgramaContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#sentencia}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSentencia(SqlEspParser.SentenciaContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#seleccion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSeleccion(SqlEspParser.SeleccionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#listaCampos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaCampos(SqlEspParser.ListaCamposContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#campo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCampo(SqlEspParser.CampoContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#funcionAgregacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncionAgregacion(SqlEspParser.FuncionAgregacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#tabla}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTabla(SqlEspParser.TablaContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#uniones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUniones(SqlEspParser.UnionesContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#dondeClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDondeClause(SqlEspParser.DondeClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#condicion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicion(SqlEspParser.CondicionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#condicionOr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicionOr(SqlEspParser.CondicionOrContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#condicionAnd}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicionAnd(SqlEspParser.CondicionAndContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#condicionSimple}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicionSimple(SqlEspParser.CondicionSimpleContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#condicionBase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondicionBase(SqlEspParser.CondicionBaseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#operador}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperador(SqlEspParser.OperadorContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#valor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValor(SqlEspParser.ValorContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#listaValores}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaValores(SqlEspParser.ListaValoresContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#agruparClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAgruparClause(SqlEspParser.AgruparClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#listaAgrupacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaAgrupacion(SqlEspParser.ListaAgrupacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#ordenarClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrdenarClause(SqlEspParser.OrdenarClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#listaOrdenamiento}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaOrdenamiento(SqlEspParser.ListaOrdenamientoContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#ordenamiento}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrdenamiento(SqlEspParser.OrdenamientoContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#limitarClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLimitarClause(SqlEspParser.LimitarClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#insercion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInsercion(SqlEspParser.InsercionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#listaColumnas}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaColumnas(SqlEspParser.ListaColumnasContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#listaValoresInsert}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaValoresInsert(SqlEspParser.ListaValoresInsertContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#listaValoresIndividuales}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaValoresIndividuales(SqlEspParser.ListaValoresIndividualesContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#valorInsert}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValorInsert(SqlEspParser.ValorInsertContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#actualizacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActualizacion(SqlEspParser.ActualizacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#listaAsignaciones}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaAsignaciones(SqlEspParser.ListaAsignacionesContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#asignacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsignacion(SqlEspParser.AsignacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#eliminacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEliminacion(SqlEspParser.EliminacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#creacion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCreacion(SqlEspParser.CreacionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#listaColumnasDefinicion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListaColumnasDefinicion(SqlEspParser.ListaColumnasDefinicionContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#definicionColumna}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinicionColumna(SqlEspParser.DefinicionColumnaContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#tipoData}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTipoData(SqlEspParser.TipoDataContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#restriccionesCampo}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRestriccionesCampo(SqlEspParser.RestriccionesCampoContext ctx);
	/**
	 * Visit a parse tree produced by {@link SqlEspParser#mostrarStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMostrarStmt(SqlEspParser.MostrarStmtContext ctx);
}
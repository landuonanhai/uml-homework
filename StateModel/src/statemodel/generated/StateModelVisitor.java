// Generated from D:/Mobile homework tasks/uml-homework/StateModel/src/statemodel/StateModel.g4 by ANTLR 4.13.2
package statemodel.generated;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link StateModelParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface StateModelVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link StateModelParser#model}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModel(StateModelParser.ModelContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#st_block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSt_block(StateModelParser.St_blockContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#st_item}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSt_item(StateModelParser.St_itemContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#tr_block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTr_block(StateModelParser.Tr_blockContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#scheme}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScheme(StateModelParser.SchemeContext ctx);
	/**
	 * Visit a parse tree produced by {@link StateModelParser#link}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLink(StateModelParser.LinkContext ctx);
}
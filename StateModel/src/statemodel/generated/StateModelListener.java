// Generated from D:/Mobile homework tasks/uml-homework/StateModel/src/statemodel/StateModel.g4 by ANTLR 4.13.2
package statemodel.generated;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link StateModelParser}.
 */
public interface StateModelListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link StateModelParser#model}.
	 * @param ctx the parse tree
	 */
	void enterModel(StateModelParser.ModelContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#model}.
	 * @param ctx the parse tree
	 */
	void exitModel(StateModelParser.ModelContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#st_block}.
	 * @param ctx the parse tree
	 */
	void enterSt_block(StateModelParser.St_blockContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#st_block}.
	 * @param ctx the parse tree
	 */
	void exitSt_block(StateModelParser.St_blockContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#st_item}.
	 * @param ctx the parse tree
	 */
	void enterSt_item(StateModelParser.St_itemContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#st_item}.
	 * @param ctx the parse tree
	 */
	void exitSt_item(StateModelParser.St_itemContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#tr_block}.
	 * @param ctx the parse tree
	 */
	void enterTr_block(StateModelParser.Tr_blockContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#tr_block}.
	 * @param ctx the parse tree
	 */
	void exitTr_block(StateModelParser.Tr_blockContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#scheme}.
	 * @param ctx the parse tree
	 */
	void enterScheme(StateModelParser.SchemeContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#scheme}.
	 * @param ctx the parse tree
	 */
	void exitScheme(StateModelParser.SchemeContext ctx);
	/**
	 * Enter a parse tree produced by {@link StateModelParser#link}.
	 * @param ctx the parse tree
	 */
	void enterLink(StateModelParser.LinkContext ctx);
	/**
	 * Exit a parse tree produced by {@link StateModelParser#link}.
	 * @param ctx the parse tree
	 */
	void exitLink(StateModelParser.LinkContext ctx);
}
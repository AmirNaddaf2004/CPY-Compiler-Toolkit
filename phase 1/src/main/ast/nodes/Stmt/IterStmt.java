package main.ast.nodes.Stmt;

import main.ast.nodes.For.ForCondition;
import main.ast.nodes.expr.Expr;
import main.visitor.IVisitor;

public class IterStmt  extends Stmt {
    private Stmt stmt;
    private Expr expr;
    private ForCondition forCondition;
    private String type;

    public IterStmt() {
        stmt = null;
        expr = null;
        forCondition = null;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }


    public Expr getExpr() {
        return expr;
    }
    public void setExpr(Expr expr) {
        this.expr = expr;
    }

    public Stmt getStmt() { return stmt; }
    public void setStmt(Stmt stmt) { this.stmt = stmt; }

    public ForCondition getForCondition() { return forCondition; }
    public void setForCondition(ForCondition forCondition) { this.forCondition = forCondition; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

}

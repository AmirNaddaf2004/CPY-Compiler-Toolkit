package main.ast.nodes.ExternalDeclaration;

import main.ast.nodes.*;
import main.ast.nodes.Stmt.CompoundStmt;
import main.visitor.IVisitor;

public class FunctionDefinition extends Node {

    private DeclarationSpecifiers declarationSpecifiers;
    private Declarator declarator;
    private DecList decList;
    private CompoundStmt compoundStmt;

    public FunctionDefinition() {
        declarationSpecifiers = null;
        decList = null;
    }

    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public DeclarationSpecifiers getDecSpecifiers() { return declarationSpecifiers; }
    public void setDecSpecifiers(DeclarationSpecifiers declarationSpecifiers) { this.declarationSpecifiers = declarationSpecifiers; }

    public Declarator getDeclarator() { return declarator; }
    public void setDeclarator(Declarator declarator) { this.declarator = declarator; }

    public DecList getDecList() { return decList; }
    public void setDecList(DecList decList) { this.decList = decList; }

    public CompoundStmt getCompoundStmt() { return compoundStmt; }
    public void setCompoundStmt(CompoundStmt compoundStmt) { this.compoundStmt = compoundStmt; }
}

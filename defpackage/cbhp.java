/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

public final class cbhp {
    public final Object a;
    public final List b;
    public fdjc c;
    public fdkf d;
    private final fdjx e;
    private final feav f;

    public cbhp(fdjx fdjx2) {
        fdjx2.getClass();
        this.e = fdjx2;
        this.a = new Object();
        this.b = new ArrayList();
        this.f = new feaz();
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(fdap var1_1, fcxy var2_2) {
        block10: {
            block9: {
                block7: {
                    block8: {
                        if (!(var2_2 instanceof cbhm)) ** GOTO lbl-1000
                        var4_3 = (cbhm)var2_2;
                        var3_4 = var4_3.c;
                        if ((var3_4 & -2147483648) != 0) {
                            var4_3.c = var3_4 + -2147483648;
                            var2_2 = var4_3;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var2_2 = new cbhm(this, (fcxy)var2_2);
                        }
                        var4_3 = var2_2.a;
                        var5_5 = fcyl.a;
                        var3_4 = var2_2.c;
                        if (var3_4 == 0) break block7;
                        if (var3_4 != 1) break block8;
                        fctl.b(var4_3);
                        var1_1 = var4_3;
                        break block9;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(var4_3);
                var2_2.c = 1;
                var1_1 = var1_1.invoke(var2_2);
                if (var1_1 == var5_5) break block10;
            }
            var4_3 = this.a;
            ** synchronized (var4_3)
lbl27:
            // 1 sources

            if (fdlw.h(var2_2.u())) {
                return var1_1;
            }
            throw new CancellationException();
        }
        return var5_5;
    }

    /*
     * Exception decompiling
     */
    public final Object b(fdap var1_1, fcxy var2_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
}

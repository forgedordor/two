package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqjh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final int a() throws IOException {
        bnfb bnfbVarA = bnfe.a();
        bnfbVarA.A("getContactCount");
        bnfbVarA.v();
        int i = 0;
        bnfbVarA.n(new dqxl("COUNT(distinct $V)", new Object[]{bnfe.c.b}), "count");
        dqqj dqqjVarP = bnfbVarA.b().p();
        try {
            bndx bndxVar = (bndx) dqqjVarP;
            if (bndxVar.moveToNext()) {
                String strDe = bndxVar.de("count");
                strDe.getClass();
                i = Integer.parseInt(strDe);
            }
            fczl.a(dqqjVarP, null);
            return i;
        } finally {
        }
    }
}

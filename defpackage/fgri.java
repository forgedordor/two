package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgri extends fgsb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgri(String str) {
        super(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgsb, defpackage.fgry
    public final String a() {
        return "#cdata";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c()Lfgry; */
    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX DEBUG: Method merged with bridge method: d()Lfgsb; */
    @Override // defpackage.fgsb
    /* renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final fgri c() {
        return (fgri) super.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgsb, defpackage.fgry
    public final void e(Appendable appendable, int i, fgrl fgrlVar) throws IOException {
        appendable.append("<![CDATA[").append(m());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgsb, defpackage.fgry
    public final void f(Appendable appendable, int i, fgrl fgrlVar) throws IOException {
        appendable.append("]]>");
    }
}

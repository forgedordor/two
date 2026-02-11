package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dest extends deoe {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dest(Context context, dcfl dcflVar) {
        super(context, dcflVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.deoe
    public final defn a(String str, String str2, byte[] bArr) {
        dcfq dcfqVar = this.k;
        desq desqVar = new desq(dcfqVar, str, str2, bArr);
        dcfqVar.b(desqVar);
        return dclg.a(desqVar, new dclf() { // from class: dess
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dclf
            public final Object a(dcfx dcfxVar) {
                return Integer.valueOf(((desr) dcfxVar).a);
            }
        });
    }
}

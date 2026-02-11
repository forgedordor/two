package defpackage;

import android.text.TextUtils;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvgk implements ebvg {
    final /* synthetic */ bvgl a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvgk(bvgl bvglVar) {
        this.a = bvglVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebvg
    public final void a(String str, boolean z) {
        bvgl bvglVar = this.a;
        synchronized (bvglVar) {
            ezol ezolVar = bvglVar.k;
            String str2 = bvglVar.l;
            if (ezolVar != null && !TextUtils.isEmpty(str2)) {
                eooq.g(eoqt.t(bvglVar.m.a(ezolVar, str2, str, z).r()), cqoc.a, eoqg.a);
            }
        }
    }

    @Override // defpackage.ebvg
    public final void b() {
    }
}

package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dtvi implements dutu {
    final /* synthetic */ ejwi a;
    final /* synthetic */ Context b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtvi(ejwi ejwiVar, Context context) {
        this.a = ejwiVar;
        this.b = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dutu
    public final void a(String str, int i) {
        if (i == 1) {
            ejwi ejwiVar = this.a;
            if (ejwiVar.g()) {
                duac.d(this.b, (Class) ejwiVar.c(), str);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dutu
    public final void b(String str, int i) {
        if (i == 0) {
            ejwi ejwiVar = this.a;
            if (ejwiVar.g()) {
                duac.e(this.b, (Class) ejwiVar.c(), str);
            }
        }
    }
}

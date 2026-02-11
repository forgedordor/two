package defpackage;

import androidx.preference.Preference;

/* compiled from: PG */
/* loaded from: classes3.dex */
class cunk implements egzv<egbs> {
    final /* synthetic */ Preference a;
    final /* synthetic */ cunu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cunk(cunu cunuVar, Preference preference) {
        this.a = preference;
        this.b = cunuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egzv
    public final void a(Throwable th) {
        cunu.a.s("Error retrieving account", th);
        this.b.f.e().af(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egzv
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.b.f.e().af(this.a);
    }

    @Override // defpackage.egzv
    public final /* synthetic */ void hn() {
    }
}

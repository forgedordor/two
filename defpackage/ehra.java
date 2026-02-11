package defpackage;

import android.content.ComponentCallbacks2;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ehra implements ehrc {
    public final ea a;
    public final ehrd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehra(ea eaVar, ehrd ehrdVar) {
        this.a = eaVar;
        this.b = ehrdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehrc
    public final void a(ehrb ehrbVar) {
        ea eaVar = this.a;
        eg egVarG = eaVar.G();
        egVarG.getClass();
        ComponentCallbacks2 componentCallbacks2 = ehrbVar.b;
        egVarG.registerComponentCallbacks(componentCallbacks2);
        this.b.a(egVarG, ehrbVar);
        eaVar.P().c(new ehqz(this, egVarG, ehrbVar, componentCallbacks2));
    }
}

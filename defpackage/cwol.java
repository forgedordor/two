package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwol implements ehsl {
    final /* synthetic */ ehsm a;
    final /* synthetic */ cwom b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwol(ehsm ehsmVar, cwom cwomVar) {
        this.a = ehsmVar;
        this.b = cwomVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehsl
    public final ejwi a() {
        return ejwi.i(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003e  */
    @Override // defpackage.ehsl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture c() {
        String path;
        Uri data;
        cwom cwomVar = this.b;
        boolean zA = ((aqar) cwomVar.c.b()).a();
        Intent intent = this.a.a;
        if (!zA) {
            if (!((ewto) cwomVar.e.b()).b.contains(cwom.a(intent))) {
                if (((ewto) cwomVar.f.b()).b.contains(cwom.a(intent))) {
                    if (intent != null) {
                        Uri data2 = intent.getData();
                        if (!fdbq.f(data2 != null ? data2.getScheme() : null, "https")) {
                            if (!fdbq.f(data2 != null ? data2.getScheme() : null, "http")) {
                                if (fdbq.f(data2 != null ? data2.getScheme() : null, "rbm")) {
                                }
                            }
                        } else if (fdbq.f(data2.getHost(), "rbm.goog") && (path = data2.getPath()) != null && fdgn.t(path, "/message")) {
                            return fdxs.b(cwomVar.b, eicg.a(fcyi.a), fdjz.a, new cwoj(null, cwomVar, intent));
                        }
                    }
                }
            }
        }
        aspz aspzVar = (aspz) cwomVar.d.b();
        String scheme = (intent == null || (data = intent.getData()) == null) ? null : data.getScheme();
        enew enewVar = (enew) enfa.a.createBuilder();
        enewVar.copyOnWrite();
        enfa enfaVar = (enfa) enewVar.instance;
        enfaVar.c = 4;
        enfaVar.b |= 1;
        enewVar.copyOnWrite();
        enfa enfaVar2 = (enfa) enewVar.instance;
        enfaVar2.d = 1;
        enfaVar2.b |= 2;
        enewVar.copyOnWrite();
        enfa enfaVar3 = (enfa) enewVar.instance;
        enfaVar3.f = aspz.j(scheme) - 1;
        enfaVar3.b |= 8;
        aspzVar.e((enfa) enewVar.build(), null, scheme, null);
        return fdxs.b(cwomVar.b, eicg.a(fcyi.a), fdjz.a, new cwok(null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehsl
    public final /* synthetic */ ehsj e() {
        return ehsk.a();
    }

    @Override // defpackage.ehsl
    public final /* synthetic */ void b() {
    }

    @Override // defpackage.ehsl
    public final /* synthetic */ void d() {
    }
}

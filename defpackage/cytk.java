package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import j$.util.Optional;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cytk implements agzt {
    private final Optional a;
    private final fcsu b;
    private agzy c;
    private boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cytk(Optional optional, fcsu fcsuVar) {
        this.a = optional;
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [bvqv, java.lang.Object] */
    @Override // defpackage.agzt
    public final eiju b() {
        Optional optional = this.a;
        optional.isPresent();
        return optional.get().e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agzt
    public final void c(agzy agzyVar, ViewGroup viewGroup) {
        viewGroup.getClass();
        this.c = agzyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agzt
    public final void d() {
        if (this.d) {
            this.d = false;
            agzy agzyVar = this.c;
            if (agzyVar != null) {
                agzyVar.b();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agzt
    public final boolean e(Context context, ViewGroup viewGroup, boolean z) throws IOException {
        ((cyta) this.b.b()).a(context, 3);
        this.d = true;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agzt
    public final int f() {
        return 16;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.agzt
    public final /* synthetic */ int n() {
        return agzs.a();
    }

    @Override // defpackage.agzt
    public final /* synthetic */ void g() {
    }
}

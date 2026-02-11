package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rie implements rgn, rgm {
    public final rgo a;
    public final rgm b;
    public volatile Object c;
    public volatile rgk d;
    private volatile int e;
    private volatile rgj f;
    private volatile rlp g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rie(rgo rgoVar, rgm rgmVar) {
        this.a = rgoVar;
        this.b = rgmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rgn
    public final void a() {
        rlp rlpVar = this.g;
        if (rlpVar != null) {
            rlpVar.c.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0113 A[Catch: IOException -> 0x011b, TRY_ENTER, TryCatch #4 {IOException -> 0x011b, blocks: (B:17:0x00a9, B:36:0x0113, B:37:0x011a), top: B:67:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0145  */
    @Override // defpackage.rgn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b() throws Throwable {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.c != null) {
            Object obj = this.c;
            this.c = null;
            try {
                try {
                    int i = rvd.a;
                    long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    try {
                        rgo rgoVar = this.a;
                        rfi rfiVarA = rgoVar.c.a().a(obj);
                        Object objA = rfiVarA.a();
                        red redVarA = rgoVar.c.a().b.a(objA.getClass());
                        try {
                            if (redVarA == null) {
                                throw new rbm(objA.getClass());
                            }
                            rgl rglVar = new rgl(redVarA, objA, rgoVar.h);
                            z = true;
                            rgk rgkVar = new rgk(this.g.a, rgoVar.m);
                            riy riyVarD = rgoVar.d();
                            riyVarD.c(rgkVar, rglVar);
                            if (Log.isLoggable("SourceGenerator", 2)) {
                                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + rgkVar.toString() + ", data: " + String.valueOf(obj) + ", encoder: " + redVarA.toString() + ", duration: " + rvd.a(jElapsedRealtimeNanos));
                            }
                            if (riyVarD.a(rgkVar) == null) {
                                if (Log.isLoggable("SourceGenerator", 3)) {
                                    Log.d("SourceGenerator", "Attempt to write: " + String.valueOf(this.d) + ", data: " + String.valueOf(obj) + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
                                }
                                try {
                                    this.b.d(this.g.a, rfiVarA.a(), this.g.c, this.g.c.eX(), this.g.a);
                                    return true;
                                } catch (Throwable th) {
                                    th = th;
                                    z3 = true;
                                    if (!z3) {
                                        this.g.c.e();
                                    }
                                    throw th;
                                }
                            }
                            this.d = rgkVar;
                            this.f = new rgj(Collections.singletonList(this.g.a), rgoVar, this);
                            this.g.c.e();
                        } catch (Throwable th2) {
                            th = th2;
                            z3 = false;
                            if (!z3) {
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (IOException e) {
                    e = e;
                    z = true;
                    if (Log.isLoggable("SourceGenerator", 3)) {
                        Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e);
                    }
                    if (this.f == null) {
                    }
                    this.f = null;
                    this.g = null;
                    z2 = false;
                    while (!z2) {
                    }
                    return z2;
                }
            } catch (IOException e2) {
                e = e2;
                if (Log.isLoggable("SourceGenerator", 3)) {
                }
                if (this.f == null) {
                }
                this.f = null;
                this.g = null;
                z2 = false;
                while (!z2) {
                }
                return z2;
            }
        } else {
            z = true;
        }
        if (this.f == null && this.f.b()) {
            return z;
        }
        this.f = null;
        this.g = null;
        z2 = false;
        while (!z2) {
            int i2 = this.e;
            rgo rgoVar2 = this.a;
            if (i2 >= rgoVar2.f().size()) {
                break;
            }
            List listF = rgoVar2.f();
            int i3 = this.e;
            this.e = i3 + 1;
            this.g = (rlp) listF.get(i3);
            if (this.g != null && (rgoVar2.o.c(this.g.c.eX()) || rgoVar2.h(this.g.c.a()))) {
                this.g.c.g(rgoVar2.n, new rid(this, this.g));
                z2 = z;
            }
        }
        return z2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rgm
    public final void c(res resVar, Exception exc, rfg rfgVar, reb rebVar) {
        this.b.c(resVar, exc, rfgVar, this.g.c.eX());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rgm
    public final void d(res resVar, Object obj, rfg rfgVar, reb rebVar, res resVar2) {
        this.b.d(resVar, obj, rfgVar, this.g.c.eX(), resVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean e(rlp rlpVar) {
        rlp rlpVar2 = this.g;
        return rlpVar2 != null && rlpVar2 == rlpVar;
    }
}

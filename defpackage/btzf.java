package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class btzf extends dqpg {
    public long a;
    public axcm b;
    public String c;
    public Uri d;
    public boolean e;
    public boolean f;
    public long g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public btzf() {
        super(buat.f());
        this.b = null;
        this.e = true;
        this.f = false;
        this.g = 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final btzd a() {
        btze btzeVar = new btze();
        btzeVar.aD(aB());
        btzeVar.a = this.a;
        btzeVar.b = this.b;
        btzeVar.c = this.c;
        btzeVar.d = this.d;
        btzeVar.e = this.e;
        btzeVar.f = this.f;
        btzeVar.g = this.g;
        btzeVar.cM = aC();
        return btzeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(boolean z) {
        aE(5);
        this.f = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(boolean z) {
        int i = this.aB;
        if (i < 60400) {
            dqru.x("is_self_profile_shareable", i);
        }
        aE(4);
        this.e = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str) {
        aE(2);
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(axcm axcmVar) {
        aE(1);
        this.b = axcmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(Uri uri) {
        aE(3);
        this.d = uri;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(long j) {
        aE(6);
        this.g = j;
    }
}

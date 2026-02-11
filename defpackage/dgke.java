package defpackage;

import j$.util.Optional;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgke {
    public volatile dhip a;
    public volatile String b;
    public final Optional c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgke(String str, Optional optional) {
        this.b = str;
        this.c = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String g(String str, Object... objArr) {
        return objArr.length == 0 ? str : String.format(Locale.US, str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str, Object... objArr) {
        dhja.d(this.a, "%s [%s]", g(str, objArr), this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str, Object... objArr) {
        dhja.h(this.a, "%s [%s]", g(str, objArr), this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Throwable th, String str, Object... objArr) {
        dhja.j(th, this.a, "%s [%s]", g(str, objArr), this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str, Object... objArr) {
        dhja.l(this.a, "%s [%s]", g(str, objArr), this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(String str, Object... objArr) {
        dhja.r(this.a, "%s [%s]", g(str, objArr), this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(Throwable th, String str, Object... objArr) {
        dhja.t(th, this.a, "%s [%s]", g(str, objArr), this.b);
    }
}

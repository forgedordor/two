package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes.dex */
public class mhp extends IOException {
    public final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mhp(int i) {
        this.a = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public mhp(String str, Throwable th, int i) {
        super(str, th);
        this.a = i;
    }

    public mhp(Throwable th, int i) {
        super(th);
        this.a = i;
    }
}

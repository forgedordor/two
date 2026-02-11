package defpackage;

import java.util.Enumeration;
import java.util.HashMap;

/* compiled from: PG */
/* loaded from: classes.dex */
final class boe implements Enumeration {
    int a = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        int i = this.a;
        String str = boh.d;
        return i < 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Enumeration
    public final /* bridge */ /* synthetic */ Object nextElement() {
        this.a++;
        return new HashMap();
    }
}

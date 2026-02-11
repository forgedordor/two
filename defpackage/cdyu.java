package defpackage;

import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdyu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(cbcw cbcwVar) {
        Bundle bundleA = cbcwVar.a();
        if (bundleA == null) {
            return 0;
        }
        return bundleA.getInt("delete_count");
    }
}

package defpackage;

import android.os.StrictMode;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxbj implements bxei {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxei
    public final StrictMode.ThreadPolicy a() {
        return new StrictMode.ThreadPolicy.Builder().detectNetwork().detectDiskReads().detectDiskWrites().penaltyLog().build();
    }
}

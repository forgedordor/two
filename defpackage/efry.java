package defpackage;

import com.google.android.setupcompat.ISetupCompatService;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class efry {
    final ISetupCompatService a;
    final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efry(int i) {
        this(i, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public efry(int i, ISetupCompatService iSetupCompatService) {
        this.b = i;
        this.a = iSetupCompatService;
        if (i == 4) {
            efrt.c(iSetupCompatService, "CompatService cannot be null when state is connected");
        }
    }
}

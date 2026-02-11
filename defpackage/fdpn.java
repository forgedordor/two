package defpackage;

/* loaded from: classes6.dex */
public final class fdpn {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ fdpl a(fdpl fdplVar, int i, int i2) {
        if (1 == (i2 & 1)) {
            i = -2;
        }
        if (i < 0 && i != -2) {
            i = -1;
        }
        int i3 = i == -1 ? 2 : 1;
        if (i == -1) {
            i = 0;
        }
        int i4 = i;
        return fdplVar instanceof fdww ? fdwv.a((fdww) fdplVar, null, i4, i3, 1) : new fdwb(fdplVar, null, i4, i3, 2);
    }
}

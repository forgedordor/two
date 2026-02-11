package defpackage;

import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgtm extends fguu {
    final String a;
    final Pattern b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgtm(String str, Pattern pattern) {
        this.a = fgrb.b(str);
        this.b = pattern;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fguu
    public final boolean a(fgrs fgrsVar, fgrs fgrsVar2) {
        String str = this.a;
        return fgrsVar2.W(str) && this.b.matcher(fgrsVar2.hS(str)).find();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return String.format("[%s~=%s]", this.a, this.b.toString());
    }
}

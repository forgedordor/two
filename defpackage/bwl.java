package defpackage;

import android.util.Range;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bwl extends bwi {
    public final Range c;
    public final int d = -1;
    public final int e = -1;
    public final Range f;
    public final int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwl(Range range, Range range2, int i) {
        this.c = range;
        this.f = range2;
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwi
    public final int a() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwi
    public final Range b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bwi
    public final Range c() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bwi) {
            bwi bwiVar = (bwi) obj;
            if (this.c.equals(bwiVar.b())) {
                bwiVar.e();
                bwiVar.f();
                if (this.f.equals(bwiVar.c()) && this.g == bwiVar.a()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((~((~((this.c.hashCode() ^ 1000003) * 1000003)) * 1000003)) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AudioSpec{bitrate=" + this.c + ", sourceFormat=-1, source=-1, sampleRate=" + this.f + ", channelCount=" + this.g + "}";
    }

    @Override // defpackage.bwi
    public final void e() {
    }

    @Override // defpackage.bwi
    public final void f() {
    }
}

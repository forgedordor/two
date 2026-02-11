package defpackage;

import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqzq implements Serializable, dqzr {
    private static final long serialVersionUID = -2512461138929551103L;
    private final ewut a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqzq(ewut ewutVar) {
        if (ewutVar == null) {
            throw new NullPointerException("Null value");
        }
        this.a = ewutVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqzr
    public final ewut a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return dqzr.class;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dqzr) {
            return this.a.equals(((dqzr) obj).a());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return this.a.hashCode() ^ 1335633679;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.android.libraries.geller.annotations.GellerCorpusKey(" + this.a + ')';
    }
}

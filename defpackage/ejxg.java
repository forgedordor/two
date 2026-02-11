package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejxg implements Iterable {
    final /* synthetic */ CharSequence a;
    final /* synthetic */ ejxk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejxg(ejxk ejxkVar, CharSequence charSequence) {
        this.a = charSequence;
        this.b = ejxkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return this.b.h(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ejwc ejwcVar = new ejwc(", ");
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        ejwcVar.i(sb, this);
        sb.append(']');
        return sb.toString();
    }
}

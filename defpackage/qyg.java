package defpackage;

import com.android.vcard.VCardEntry;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qyg implements VCardEntry.EntryElementIterator {
    final /* synthetic */ VCardEntry a;
    private StringBuilder b;
    private boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qyg(VCardEntry vCardEntry) {
        this.a = vCardEntry;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.vcard.VCardEntry.EntryElementIterator
    public final boolean onElement(qym qymVar) {
        if (!this.c) {
            this.b.append(", ");
            this.c = false;
        }
        StringBuilder sb = this.b;
        sb.append("[");
        sb.append(qymVar);
        sb.append("]");
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.vcard.VCardEntry.EntryElementIterator
    public final void onElementGroupEnded() {
        this.b.append("\n");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.vcard.VCardEntry.EntryElementIterator
    public final void onElementGroupStarted(VCardEntry.EntryLabel entryLabel) {
        StringBuilder sb = this.b;
        sb.append(entryLabel);
        sb.append(": ");
        this.c = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.vcard.VCardEntry.EntryElementIterator
    public final void onIterationEnded() {
        this.b.append("]]\n");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.vcard.VCardEntry.EntryElementIterator
    public final void onIterationStarted() {
        StringBuilder sb = new StringBuilder();
        this.b = sb;
        sb.append("[[hash: ");
        sb.append(this.a.hashCode());
        sb.append("\n");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.b.toString();
    }
}

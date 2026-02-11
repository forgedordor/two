package defpackage;

import android.database.DataSetObserver;

/* compiled from: PG */
/* loaded from: classes.dex */
final class liw extends DataSetObserver {
    final /* synthetic */ lix a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public liw(lix lixVar) {
        this.a = lixVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.database.DataSetObserver
    public final void onChanged() {
        lix lixVar = this.a;
        lixVar.b = true;
        lixVar.notifyDataSetChanged();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        lix lixVar = this.a;
        lixVar.b = false;
        lixVar.notifyDataSetInvalidated();
    }
}

package defpackage;

import android.os.AsyncTask;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bxgs extends AsyncTask {
    private final ejxr a;
    private final ejvr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxgs(ejxr ejxrVar, ejvr ejvrVar) {
        this.a = eiid.b(ejxrVar);
        this.b = eiid.a(ejvrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        return (bxgo) this.a.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
    }
}

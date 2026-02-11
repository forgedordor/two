package defpackage;

import com.google.android.gms.common.data.DataHolder;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class deuc implements dcia {
    final /* synthetic */ DataHolder a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public deuc(DataHolder dataHolder) {
        this.a = dataHolder;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcia
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        DataHolder dataHolder = this.a;
        try {
            new denx(dataHolder);
            if (dataHolder != null) {
                dataHolder.close();
            }
        } catch (Throwable th) {
            if (dataHolder != null) {
                try {
                    dataHolder.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcia
    public final void b() {
        this.a.close();
    }
}

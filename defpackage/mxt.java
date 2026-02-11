package defpackage;

import android.os.Handler;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mxt {
    public final Handler a;
    public final mrk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mxt(Handler handler, mrk mrkVar) {
        this.a = mrkVar == null ? null : handler;
        this.b = mrkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(final mpd mpdVar) {
        mpdVar.a();
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: mxi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    mpdVar.a();
                    String str = mgb.a;
                    mwk mwkVar = (mwk) this.a.b.a.j;
                    mwkVar.J(mwkVar.H(), 1013, new mez() { // from class: mvg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj) {
                        }
                    });
                }
            });
        }
    }
}

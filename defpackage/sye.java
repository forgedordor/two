package defpackage;

import com.google.android.apps.messaging.auto.MessagingTemplateScreenServiceModule;

/* compiled from: PG */
/* loaded from: classes2.dex */
public abstract class sye extends cku implements eyhy {
    private volatile eyho c;
    private final Object d = new Object();
    private boolean e = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyhx
    public final Object bb() {
        return ba().bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: ba()Leyhx; */
    @Override // defpackage.eyhy
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final eyho ba() {
        if (this.c == null) {
            synchronized (this.d) {
                if (this.c == null) {
                    this.c = new eyho(this);
                }
            }
        }
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Service
    public final void onCreate() {
        if (!this.e) {
            this.e = true;
            MessagingTemplateScreenServiceModule messagingTemplateScreenServiceModule = (MessagingTemplateScreenServiceModule) this;
            ahij ahijVar = (ahij) bb();
            messagingTemplateScreenServiceModule.d = ahijVar.c;
            ahkn ahknVar = ahijVar.b;
            messagingTemplateScreenServiceModule.e = ahknVar.oF;
            messagingTemplateScreenServiceModule.f = ahknVar.a.pb;
            messagingTemplateScreenServiceModule.g = ahknVar.b.pr;
        }
        super.onCreate();
    }
}

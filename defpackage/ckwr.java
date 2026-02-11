package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckwr implements baya {
    private final cknx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckwr(cknx cknxVar) {
        cknxVar.getClass();
        this.a = cknxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.baya
    public final void c(MessageCoreData messageCoreData) {
        if (crbf.c()) {
            ckot ckotVarA = this.a.a(messageCoreData);
            if (ckotVarA.f) {
                ckotVarA.a();
            }
        }
    }
}

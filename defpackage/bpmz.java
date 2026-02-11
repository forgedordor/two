package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bpmz extends dqpg {
    public ConversationIdType a;
    public axcm b;
    public String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bpmz() {
        super(bpoa.a().M());
        this.a = barn.a;
        this.b = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bpmx a() {
        bpmy bpmyVar = new bpmy();
        bpmyVar.aD(aB());
        bpmyVar.a = this.a;
        bpmyVar.b = this.b;
        bpmyVar.c = this.c;
        bpmyVar.cM = aC();
        return bpmyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(ConversationIdType conversationIdType) {
        aE(0);
        this.a = conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str) {
        aE(2);
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(axcm axcmVar) {
        aE(1);
        this.b = axcmVar;
    }
}

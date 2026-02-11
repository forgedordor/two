package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public class bpdg extends dqpg {
    public MessageIdType a;
    public String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bpdg() {
        super(bped.b().M());
        this.a = bary.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bpde a() {
        bpdf bpdfVar = new bpdf();
        bpdfVar.aD(aB());
        bpdfVar.a = this.a;
        bpdfVar.b = this.b;
        bpdfVar.cM = aC();
        return bpdfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(MessageIdType messageIdType) {
        aE(0);
        this.a = messageIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str) {
        aE(1);
        this.b = str;
    }
}

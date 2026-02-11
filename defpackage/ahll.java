package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahll implements cspu {
    final /* synthetic */ ahmz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahll(ahmz ahmzVar) {
        this.a = ahmzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cspu
    public final csps a(ParticipantsTable.BindData bindData) {
        ahnh ahnhVar = this.a.a.a;
        return new csps(ahnhVar.qi, ahnhVar.Ar, ahnhVar.zP, ahnhVar.sL, ahnhVar.yD, (dqsn) ahnhVar.qq.b(), (fdjx) ahnhVar.oS.b(), bindData);
    }
}

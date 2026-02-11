package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahim implements cspn {
    final /* synthetic */ ahjq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahim(ahjq ahjqVar) {
        this.a = ahjqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cspn
    public final cspl a(MessagesTable.BindData bindData) {
        ahjq ahjqVar = this.a;
        return new cspl(ahjqVar.b.cu, ahjqVar.a.a.Gz, bindData);
    }
}

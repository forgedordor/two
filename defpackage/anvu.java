package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.recipient.DefaultRecipient;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.android.apps.messaging.shared.datamodel.data.common.ParticipantColor;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ProfilesTable;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anvu {
    public final ParticipantsTable.BindData a;
    public final bncf b;
    public final ProfilesTable.BindData c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anvu(fcsu fcsuVar, fcsu fcsuVar2, ParticipantsTable.BindData bindData, bncf bncfVar, ProfilesTable.BindData bindData2) {
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.a = bindData;
        this.b = bncfVar;
        this.c = bindData2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Uri a(Recipient recipient, cpbl cpblVar) {
        Uri uriK;
        cpblVar.getClass();
        if (cpblVar != cpbl.b) {
            Uri uriA = ((axjf) this.e.b()).a(this.a);
            uriA.getClass();
            return uriA;
        }
        chpq chpqVarP = recipient.p();
        if (chpqVarP == chpq.PROFILE_CONTACT_SOURCE || chpqVarP == chpq.PROFILE_UNSPECIFIED_SOURCE) {
            bncf bncfVar = this.b;
            uriK = (bncfVar != null ? bncfVar.k() : null) != null ? bncfVar.k() : this.a.x();
        }
        return c(recipient, uriK);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final chpq b() {
        chpq chpqVarG = this.a.G();
        chpqVarG.getClass();
        return chpqVarG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri c(Recipient recipient, Uri uri) {
        cpbn cpbnVar = (cpbn) this.d.b();
        String strW = recipient.w();
        ParticipantColor participantColorJ = recipient.J();
        boolean zD = recipient.D();
        boolean z = false;
        if (recipient.H() != null && recipient.H().b()) {
            z = true;
        }
        Uri uriG = cpbnVar.g(uri, strW, ((DefaultRecipient) recipient).c, participantColorJ, zD, z, recipient.z());
        uriG.getClass();
        return uriG;
    }
}

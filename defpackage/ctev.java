package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctev extends cteo {
    public cgbn ag;
    public cmqa ah;
    public cavd ai;
    public cmpz aj;
    public axpe ak;
    private String al;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aX() {
        G().finish();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dn
    public final Dialog gK(Bundle bundle) {
        this.aj = this.ah.a();
        this.al = this.ah.b(z(), this.aj);
        AlertDialog.Builder builder = new AlertDialog.Builder(G());
        final int i = this.m.getInt("action_index");
        if (i < 0 || i > 1) {
            return builder.create();
        }
        builder.setTitle(R.string.low_storage_space_notification_and_dialog_title).setMessage(i != 0 ? Z(R.string.delete_oldest_messages_confirmation, this.al) : Z(R.string.delete_all_media_confirmation, this.al)).setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: ctet
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ctev ctevVar = this.a;
                ctevVar.hh();
                ctevVar.aX();
            }
        }).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: cteu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x007a  */
            @Override // android.content.DialogInterface.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(DialogInterface dialogInterface, int i2) {
                long j;
                long j2;
                long j3;
                ctev ctevVar = this.a;
                ctevVar.hh();
                cmpz cmpzVar = ctevVar.aj;
                long j4 = cmqa.a;
                int i3 = cmpzVar.b;
                if (i3 == 109) {
                    j = cmpzVar.a;
                    j2 = cmqa.b;
                } else if (i3 == 119) {
                    j = cmpzVar.a;
                    j2 = cmqa.a;
                } else {
                    if (i3 != 121) {
                        j3 = -1;
                        if (i == 0) {
                            if (((Boolean) ctew.a.e()).booleanValue()) {
                                cavd cavdVar = ctevVar.ai;
                                cavb cavbVar = (cavb) cavc.a.createBuilder();
                                cavbVar.copyOnWrite();
                                cavc cavcVar = (cavc) cavbVar.instance;
                                cavcVar.c = 1;
                                cavcVar.b = 1 | cavcVar.b;
                                cavbVar.copyOnWrite();
                                cavc cavcVar2 = (cavc) cavbVar.instance;
                                cavcVar2.b = 2 | cavcVar2.b;
                                cavcVar2.d = j3;
                                cavdVar.a((cavc) cavbVar.build());
                            } else {
                                ctevVar.ak.b(2, j3).s();
                            }
                        } else if (((Boolean) ctew.a.e()).booleanValue()) {
                            cavd cavdVar2 = ctevVar.ai;
                            cavb cavbVar2 = (cavb) cavc.a.createBuilder();
                            cavbVar2.copyOnWrite();
                            cavc cavcVar3 = (cavc) cavbVar2.instance;
                            cavcVar3.c = 0;
                            cavcVar3.b = 1 | cavcVar3.b;
                            cavbVar2.copyOnWrite();
                            cavc cavcVar4 = (cavc) cavbVar2.instance;
                            cavcVar4.b = 2 | cavcVar4.b;
                            cavcVar4.d = j3;
                            cavdVar2.a((cavc) cavbVar2.build());
                        } else {
                            ctevVar.ak.b(1, j3).s();
                        }
                        ctevVar.aX();
                        ctevVar.ag.i();
                    }
                    j = cmpzVar.a;
                    j2 = cmqa.c;
                }
                j3 = j * j2;
                if (i == 0) {
                }
                ctevVar.aX();
                ctevVar.ag.i();
            }
        });
        return builder.create();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dn, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        aX();
    }
}

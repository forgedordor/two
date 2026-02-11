package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.youtube.YouTubePlayerActionListener_Receiver;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dbai {
    public final Context a;
    public final fdap b;
    public final fdap c;
    private final efwo d;
    private final egif e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dbai(Context context, efwo efwoVar, egif egifVar) {
        context.getClass();
        efwoVar.getClass();
        egifVar.getClass();
        this.a = context;
        this.d = efwoVar;
        this.e = egifVar;
        this.b = new elge(new dbah(this, null));
        this.c = new elge(new dbag(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, fcxy fcxyVar) {
        dbaf dbafVar;
        Object obj;
        if (fcxyVar instanceof dbaf) {
            dbafVar = (dbaf) fcxyVar;
            int i2 = dbafVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dbafVar.e = i2 - Integer.MIN_VALUE;
            } else {
                dbafVar = new dbaf(this, fcxyVar);
            }
        }
        Object obj2 = dbafVar.c;
        fcyl fcylVar = fcyl.a;
        int i3 = dbafVar.e;
        if (i3 == 0) {
            fctl.b(obj2);
            Context context = this.a;
            final Intent intentPutExtra = new Intent().setComponent(new ComponentName(context, (Class<?>) YouTubePlayerActionListener_Receiver.class)).setAction("com.google.android.apps.messaging.youtube.action.YOUTUBE_PLAYER").putExtra("com.google.android.apps.messaging.youtube.extra.YOUTUBE_PLAYER_ACTION", i);
            intentPutExtra.getClass();
            dbafVar.a = context;
            dbafVar.b = i;
            dbafVar.e = 1;
            egif egifVar = this.e;
            Object objC = fdxs.c(eooq.f(eork.f(egifVar.c.c(this.d), egifVar.a()), new ejvr() { // from class: egid
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj3) {
                    List list = (List) obj3;
                    egbe egbeVar = (egbe) list.get(0);
                    Long l = (Long) list.get(1);
                    ejwl.b(egbeVar.c() == 2, "Account is not enabled");
                    Intent intent = intentPutExtra;
                    intent.putExtra("account_external_version", 1);
                    efyp.c(intent, egbeVar.a());
                    intent.putExtra("account_user_id", egbeVar.b().c);
                    intent.putExtra("account_instance", l.longValue());
                    return intent;
                }
            }, eoqg.a), dbafVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            obj = context;
            obj2 = objC;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = dbafVar.b;
            obj = dbafVar.a;
            fctl.b(obj2);
        }
        PendingIntent pendingIntentD = ebsn.d((Context) obj, i, (Intent) obj2, VCardConfig.FLAG_APPEND_TYPE_PARAM);
        if (pendingIntentD != null) {
            return pendingIntentD;
        }
        throw new IllegalStateException("Required value was null.");
    }
}

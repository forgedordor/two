package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.apps.messaging.R;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kwr implements kux {
    public final Context a;
    public final Notification.Builder b;
    public final kvq c;
    private final Bundle d;
    private int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0429  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kwr(kvq kvqVar) {
        ArrayList arrayList;
        int i;
        Bundle[] bundleArr;
        kvf kvfVarE;
        int i2;
        new ArrayList();
        this.d = new Bundle();
        this.c = kvqVar;
        Context context = kvqVar.a;
        this.a = context;
        Notification.Builder builder = new Notification.Builder(kvqVar.a, kvqVar.F);
        this.b = builder;
        Notification notification = kvqVar.N;
        Bundle[] bundleArr2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(kvqVar.e).setContentText(kvqVar.f).setContentInfo(kvqVar.j).setContentIntent(kvqVar.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(kvqVar.h, (notification.flags & 128) != 0).setNumber(kvqVar.k).setProgress(kvqVar.r, kvqVar.s, kvqVar.t);
        IconCompat iconCompat = kvqVar.i;
        builder.setLargeIcon(iconCompat == null ? null : kzt.c(iconCompat, context));
        builder.setSubText(kvqVar.p).setUsesChronometer(kvqVar.n).setPriority(kvqVar.l);
        kwk kwkVar = kvqVar.o;
        if (kwkVar instanceof kvv) {
            kvv kvvVar = (kvv) kwkVar;
            PendingIntent pendingIntent = kvvVar.b;
            kvf kvfVarE2 = pendingIntent == null ? kvvVar.e(R.drawable.ic_call_decline, R.string.call_notification_hang_up_action, kvvVar.f, R.color.call_notification_decline_color, kvvVar.c) : kvvVar.e(R.drawable.ic_call_decline, R.string.call_notification_decline_action, kvvVar.f, R.color.call_notification_decline_color, pendingIntent);
            PendingIntent pendingIntent2 = kvvVar.a;
            if (pendingIntent2 == null) {
                kvfVarE = null;
            } else {
                boolean z = kvvVar.d;
                kvfVarE = kvvVar.e(true != z ? R.drawable.ic_call_answer : R.drawable.ic_call_answer_video, true != z ? R.string.call_notification_answer_action : R.string.call_notification_answer_video_action, kvvVar.e, R.color.call_notification_answer_color, pendingIntent2);
            }
            ArrayList arrayList2 = new ArrayList(3);
            arrayList2.add(kvfVarE2);
            ArrayList arrayList3 = kvvVar.g.b;
            if (arrayList3 != null) {
                int size = arrayList3.size();
                i2 = 2;
                for (int i3 = 0; i3 < size; i3++) {
                    kvf kvfVar = (kvf) arrayList3.get(i3);
                    if (kvfVar.f) {
                        arrayList2.add(kvfVar);
                    } else if (kvfVar == null || !kvfVar.a.getBoolean("key_action_priority")) {
                        arrayList2.add(kvfVar);
                        i2--;
                    }
                    if (kvfVarE != null && i2 == 1) {
                        arrayList2.add(kvfVarE);
                        i2 = 0;
                    }
                }
            } else {
                i2 = 2;
            }
            if (kvfVarE != null && i2 > 0) {
                arrayList2.add(kvfVarE);
            }
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                a((kvf) arrayList2.get(i4));
            }
        } else {
            ArrayList arrayList4 = kvqVar.b;
            int size3 = arrayList4.size();
            for (int i5 = 0; i5 < size3; i5++) {
                a((kvf) arrayList4.get(i5));
            }
        }
        Bundle bundle = kvqVar.B;
        if (bundle != null) {
            this.d.putAll(bundle);
        }
        this.b.setShowWhen(kvqVar.m);
        this.b.setLocalOnly(kvqVar.x);
        this.b.setGroup(kvqVar.u);
        this.b.setSortKey(kvqVar.w);
        this.b.setGroupSummary(kvqVar.v);
        this.e = kvqVar.K;
        this.b.setCategory(kvqVar.A);
        this.b.setColor(kvqVar.C);
        this.b.setVisibility(kvqVar.D);
        this.b.setPublicVersion(kvqVar.E);
        this.b.setSound(notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList<kxa> arrayList5 = kvqVar.c;
            if (arrayList5 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList5.size());
                for (kxa kxaVar : arrayList5) {
                    String strConcat = kxaVar.c;
                    if (strConcat == null) {
                        if (kxaVar.a != null) {
                            CharSequence charSequence = kxaVar.a;
                            Objects.toString(charSequence);
                            strConcat = "name:".concat(String.valueOf(charSequence));
                        } else {
                            strConcat = "";
                        }
                    }
                    arrayList.add(strConcat);
                }
            }
            ArrayList arrayList6 = kvqVar.Q;
            if (arrayList == null) {
                arrayList = arrayList6;
            } else if (arrayList6 != null) {
                css cssVar = new css(arrayList.size() + arrayList6.size());
                cssVar.addAll(arrayList);
                cssVar.addAll(arrayList6);
                arrayList = new ArrayList(cssVar);
            }
        } else {
            arrayList = kvqVar.Q;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.b.addPerson((String) it.next());
            }
        }
        if (kvqVar.d.size() > 0) {
            Bundle bundle2 = kvqVar.b().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            int i6 = 0;
            while (i6 < kvqVar.d.size()) {
                String string = Integer.toString(i6);
                kvf kvfVar2 = (kvf) kvqVar.d.get(i6);
                Bundle bundle5 = new Bundle();
                IconCompat iconCompatA = kvfVar2.a();
                bundle5.putInt("icon", iconCompatA != null ? iconCompatA.a() : 0);
                bundle5.putCharSequence(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_TITLE, kvfVar2.h);
                bundle5.putParcelable("actionIntent", kvfVar2.i);
                Bundle bundle6 = new Bundle(kvfVar2.a);
                bundle6.putBoolean("android.support.allowGeneratedReplies", kvfVar2.c);
                bundle5.putBundle("extras", bundle6);
                kxb[] kxbVarArr = kvfVar2.b;
                if (kxbVarArr == null) {
                    bundleArr = bundleArr2;
                } else {
                    bundleArr = new Bundle[kxbVarArr.length];
                    int i7 = 0;
                    while (i7 < kxbVarArr.length) {
                        kxb kxbVar = kxbVarArr[i7];
                        kxb[] kxbVarArr2 = kxbVarArr;
                        Bundle bundle7 = new Bundle();
                        Bundle[] bundleArr3 = bundleArr;
                        int i8 = i7;
                        bundle7.putString("resultKey", kxbVar.a);
                        bundle7.putCharSequence(ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL, kxbVar.b);
                        bundle7.putCharSequenceArray("choices", kxbVar.c);
                        bundle7.putBoolean("allowFreeFormInput", kxbVar.d);
                        bundle7.putBundle("extras", kxbVar.f);
                        Set set = kxbVar.g;
                        if (!set.isEmpty()) {
                            ArrayList<String> arrayList7 = new ArrayList<>(set.size());
                            Iterator it2 = set.iterator();
                            while (it2.hasNext()) {
                                arrayList7.add((String) it2.next());
                            }
                            bundle7.putStringArrayList("allowedDataTypes", arrayList7);
                        }
                        bundleArr3[i8] = bundle7;
                        i7 = i8 + 1;
                        kxbVarArr = kxbVarArr2;
                        bundleArr = bundleArr3;
                    }
                }
                bundle5.putParcelableArray("remoteInputs", bundleArr);
                bundle5.putBoolean("showsUserInterface", kvfVar2.d);
                bundle5.putInt("semanticAction", kvfVar2.e);
                bundle4.putBundle(string, bundle5);
                i6++;
                bundleArr2 = null;
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            kvqVar.b().putBundle("android.car.EXTENSIONS", bundle2);
            this.d.putBundle("android.car.EXTENSIONS", bundle3);
        }
        Object obj = kvqVar.P;
        if (obj != null) {
            this.b.setSmallIcon((Icon) obj);
        }
        this.b.setExtras(kvqVar.B);
        this.b.setRemoteInputHistory(null);
        this.b.setBadgeIconType(kvqVar.G);
        this.b.setSettingsText(kvqVar.q);
        this.b.setShortcutId(kvqVar.H);
        this.b.setTimeoutAfter(kvqVar.J);
        this.b.setGroupAlertBehavior(kvqVar.K);
        if (kvqVar.z) {
            this.b.setColorized(kvqVar.y);
        }
        if (TextUtils.isEmpty(kvqVar.F)) {
            i = 0;
        } else {
            i = 0;
            this.b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            ArrayList arrayList8 = kvqVar.c;
            int size4 = arrayList8.size();
            for (int i9 = i; i9 < size4; i9++) {
                this.b.addPerson(kwy.a((kxa) arrayList8.get(i9)));
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.b.setAllowSystemGeneratedContextualActions(kvqVar.L);
            Notification.Builder builder2 = this.b;
            kvn kvnVar = kvqVar.M;
            if (kvnVar != null) {
                Notification.BubbleMetadata bubbleMetadataA = Build.VERSION.SDK_INT >= 30 ? kvl.a(kvnVar) : Build.VERSION.SDK_INT == 29 ? kvk.a(kvnVar) : null;
                builder2.setBubbleMetadata(bubbleMetadataA);
                kxx kxxVar = kvqVar.I;
                if (kxxVar != null) {
                    this.b.setLocusId(kxxVar.b);
                }
            }
        }
        if (kvqVar.O) {
            if (this.c.v) {
                this.e = 2;
            } else {
                this.e = 1;
            }
            this.b.setVibrate(null);
            this.b.setSound(null);
            notification.defaults &= -2;
            notification.defaults &= -3;
            this.b.setDefaults(notification.defaults);
            if (TextUtils.isEmpty(this.c.u)) {
                this.b.setGroup("silent");
            }
            this.b.setGroupAlertBehavior(this.e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void a(kvf kvfVar) {
        IconCompat iconCompatA = kvfVar.a();
        Notification.Action.Builder builder = new Notification.Action.Builder(iconCompatA != null ? iconCompatA.c() : null, kvfVar.h, kvfVar.i);
        kxb[] kxbVarArr = kvfVar.b;
        if (kxbVarArr != null) {
            for (RemoteInput remoteInput : kxb.a(kxbVarArr)) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = new Bundle(kvfVar.a);
        boolean z = kvfVar.c;
        bundle.putBoolean("android.support.allowGeneratedReplies", z);
        builder.setAllowGeneratedReplies(z);
        int i = kvfVar.e;
        bundle.putInt("android.support.action.semanticAction", i);
        if (Build.VERSION.SDK_INT >= 28) {
            builder.setSemanticAction(i);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            builder.setContextual(kvfVar.f);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            builder.setAuthenticationRequired(kvfVar.j);
        }
        bundle.putBoolean("android.support.action.showsUserInterface", kvfVar.d);
        builder.addExtras(bundle);
        this.b.addAction(builder.build());
    }
}

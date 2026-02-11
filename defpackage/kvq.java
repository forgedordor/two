package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.apps.messaging.R;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kvq {
    public String A;
    public Bundle B;
    public int C;
    public int D;
    Notification E;
    public String F;
    int G;
    public String H;
    kxx I;
    public long J;
    int K;
    public boolean L;
    public kvn M;
    Notification N;
    public boolean O;
    Object P;

    @Deprecated
    public ArrayList Q;
    public Context a;
    public ArrayList b;
    public ArrayList c;
    ArrayList d;
    CharSequence e;
    CharSequence f;
    public PendingIntent g;
    PendingIntent h;
    IconCompat i;
    CharSequence j;
    public int k;
    public int l;
    public boolean m;
    boolean n;
    kwk o;
    CharSequence p;
    CharSequence q;
    int r;
    int s;
    boolean t;
    public String u;
    public boolean v;
    String w;
    public boolean x;
    boolean y;
    boolean z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kvq(Context context, Notification notification) throws Resources.NotFoundException {
        kwk kwfVar;
        Bundle bundle;
        String str;
        Bundle bundle2;
        ArrayList parcelableArrayList;
        kve kveVar;
        int length;
        LocusId locusId;
        this(context, notification.getChannelId());
        Bundle bundle3 = notification.extras;
        Bundle bundle4 = notification.extras;
        if (bundle4 != null) {
            String string = bundle4.getString("android.support.v4.app.extra.COMPAT_TEMPLATE");
            if (string != null) {
                switch (string) {
                    case "androidx.core.app.NotificationCompat$BigTextStyle":
                        kwfVar = new kvj();
                        break;
                    case "androidx.core.app.NotificationCompat$BigPictureStyle":
                        kwfVar = new kvi();
                        break;
                    case "androidx.core.app.NotificationCompat$InboxStyle":
                        kwfVar = new kvy();
                        break;
                    case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle":
                        kwfVar = new kvx();
                        break;
                    case "androidx.core.app.NotificationCompat$MessagingStyle":
                        kwfVar = new kwf();
                        break;
                    case "androidx.core.app.NotificationCompat$CallStyle":
                        kwfVar = new kvv();
                        break;
                    case "androidx.core.app.NotificationCompat$ProgressStyle":
                        kwfVar = new kwj();
                        break;
                    default:
                        kwfVar = null;
                        break;
                }
                if (kwfVar == null) {
                    if (bundle4.containsKey("android.selfDisplayName") || bundle4.containsKey("android.messagingStyleUser")) {
                        kwfVar = new kwf();
                    } else if (bundle4.containsKey("android.picture") || bundle4.containsKey("android.pictureIcon")) {
                        kwfVar = new kvi();
                    } else if (bundle4.containsKey("android.bigText")) {
                        kwfVar = new kvj();
                    } else if (bundle4.containsKey("android.textLines")) {
                        kwfVar = new kvy();
                    } else if (bundle4.containsKey("android.callType")) {
                        kwfVar = new kvv();
                    } else if (bundle4.containsKey("android.progressSegments") || bundle4.containsKey("android.progressPoints")) {
                        kwfVar = new kwj();
                    } else {
                        String string2 = bundle4.getString("android.template");
                        if (string2 != null) {
                            kwfVar = string2.equals(Notification.BigPictureStyle.class.getName()) ? new kvi() : string2.equals(Notification.BigTextStyle.class.getName()) ? new kvj() : string2.equals(Notification.InboxStyle.class.getName()) ? new kvy() : (Build.VERSION.SDK_INT < 36 || !string2.equals(aao$$ExternalSyntheticApiModelOutline4.m().getName())) ? string2.equals(iy$$ExternalSyntheticApiModelOutline3.m$1().getName()) ? new kwf() : string2.equals(iy$$ExternalSyntheticApiModelOutline3.m$2().getName()) ? new kvx() : null : new kwj();
                        }
                    }
                }
                if (kwfVar == null) {
                    kwfVar = null;
                } else {
                    try {
                        kwfVar.d(bundle4);
                    } catch (ClassCastException unused) {
                    }
                }
            }
        }
        i(notification.extras.getCharSequence("android.title"));
        h(notification.extras.getCharSequence("android.text"));
        this.j = c(notification.extras.getCharSequence("android.infoText"));
        v(notification.extras.getCharSequence("android.subText"));
        this.q = c(notification.getSettingsText());
        u(kwfVar);
        this.u = notification.getGroup();
        this.v = kwq.b(notification);
        this.I = (Build.VERSION.SDK_INT < 29 || (locusId = notification.getLocusId()) == null) ? null : kxx.a(locusId);
        y(notification.when);
        this.m = notification.extras.getBoolean("android.showWhen");
        this.n = notification.extras.getBoolean("android.showChronometer");
        g((notification.flags & 16) != 0);
        p((notification.flags & 8) != 0);
        o((notification.flags & 2) != 0);
        this.x = (notification.flags & 256) != 0;
        m(notification.largeIcon);
        this.G = notification.getBadgeIconType();
        this.A = notification.category;
        this.M = kwq.a(notification);
        this.k = notification.number;
        w(notification.tickerText);
        this.g = notification.contentIntent;
        k(notification.deleteIntent);
        PendingIntent pendingIntent = notification.fullScreenIntent;
        boolean z = (notification.flags & 128) != 0;
        this.h = pendingIntent;
        z(128, z);
        Uri uri = notification.sound;
        int i = notification.audioStreamType;
        this.N.sound = uri;
        this.N.audioStreamType = i;
        this.N.audioAttributes = kvo.e(kvo.c(kvo.b(kvo.a(), 4), i));
        x(notification.vibrate);
        n(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        j(notification.defaults);
        this.l = notification.priority;
        this.C = notification.color;
        this.D = notification.visibility;
        this.E = notification.publicVersion;
        this.w = notification.getSortKey();
        this.J = notification.getTimeoutAfter();
        this.H = notification.getShortcutId();
        q(bundle3.getInt("android.progressMax"), bundle3.getInt("android.progress"), bundle3.getBoolean("android.progressIndeterminate"));
        this.L = Build.VERSION.SDK_INT >= 29 ? notification.getAllowSystemGeneratedContextualActions() : false;
        int i2 = notification.icon;
        int i3 = notification.iconLevel;
        this.N.icon = i2;
        this.N.iconLevel = i3;
        if (notification.extras == null) {
            str = "invisible_actions";
            bundle = null;
        } else {
            kwk kwkVar = kwfVar;
            bundle = new Bundle(notification.extras);
            bundle.remove("android.title");
            bundle.remove("android.text");
            bundle.remove("android.infoText");
            bundle.remove("android.subText");
            bundle.remove("android.intent.extra.CHANNEL_ID");
            bundle.remove("android.intent.extra.CHANNEL_GROUP_ID");
            bundle.remove("android.showWhen");
            bundle.remove("android.progress");
            bundle.remove("android.progressMax");
            bundle.remove("android.progressIndeterminate");
            bundle.remove("android.chronometerCountDown");
            bundle.remove("android.colorized");
            bundle.remove("android.people.list");
            bundle.remove("android.people");
            bundle.remove("android.support.sortKey");
            bundle.remove("android.support.groupKey");
            bundle.remove("android.support.isGroupSummary");
            bundle.remove("android.support.localOnly");
            bundle.remove("android.support.actionExtras");
            Bundle bundle5 = bundle.getBundle("android.car.EXTENSIONS");
            if (bundle5 != null) {
                Bundle bundle6 = new Bundle(bundle5);
                str = "invisible_actions";
                bundle6.remove(str);
                bundle.putBundle("android.car.EXTENSIONS", bundle6);
            } else {
                str = "invisible_actions";
            }
            if (kwkVar != null) {
                kwkVar.c(bundle);
            }
        }
        if (bundle != null) {
            Bundle bundle7 = this.B;
            if (bundle7 == null) {
                this.B = new Bundle(bundle);
            } else {
                bundle7.putAll(bundle);
            }
        }
        this.P = kvp.b(notification);
        Icon iconA = kvp.a(notification);
        if (iconA != null) {
            this.i = kzt.e(iconA);
        }
        if (notification.actions != null && notification.actions.length != 0) {
            Notification.Action[] actionArr = notification.actions;
            int length2 = actionArr.length;
            int i4 = 0;
            while (i4 < length2) {
                Notification.Action action = actionArr[i4];
                if (kuz.a(action) != null) {
                    Icon iconA2 = kuz.a(action);
                    kveVar = new kve((kzt.b(iconA2) == 2 && kzt.a(iconA2) == 0) ? null : kzt.e(iconA2), action.title, action.actionIntent);
                } else {
                    kveVar = new kve(action.icon, action.title, action.actionIntent);
                }
                RemoteInput[] remoteInputArrB = kuy.b(action);
                if (remoteInputArrB != null && (length = remoteInputArrB.length) != 0) {
                    int i5 = 0;
                    while (i5 < length) {
                        RemoteInput remoteInput = remoteInputArrB[i5];
                        String resultKey = remoteInput.getResultKey();
                        Notification.Action[] actionArr2 = actionArr;
                        HashSet hashSet = new HashSet();
                        RemoteInput[] remoteInputArr = remoteInputArrB;
                        Bundle bundle8 = new Bundle();
                        if (resultKey == null) {
                            throw new IllegalArgumentException("Result key can't be null");
                        }
                        CharSequence label = remoteInput.getLabel();
                        CharSequence[] choices = remoteInput.getChoices();
                        boolean allowFreeFormInput = remoteInput.getAllowFreeFormInput();
                        int i6 = length2;
                        Bundle extras = remoteInput.getExtras();
                        if (extras != null) {
                            bundle8.putAll(extras);
                        }
                        Set allowedDataTypes = remoteInput.getAllowedDataTypes();
                        if (allowedDataTypes != null) {
                            Iterator it = allowedDataTypes.iterator();
                            while (it.hasNext()) {
                                hashSet.add((String) it.next());
                                bundle8 = bundle8;
                            }
                        }
                        kveVar.c(new kxb(resultKey, label, choices, allowFreeFormInput, Build.VERSION.SDK_INT >= 29 ? remoteInput.getEditChoicesBeforeSending() : 0, bundle8, hashSet));
                        i5++;
                        actionArr = actionArr2;
                        remoteInputArrB = remoteInputArr;
                        length2 = i6;
                    }
                }
                Notification.Action[] actionArr3 = actionArr;
                int i7 = length2;
                kveVar.a = kva.a(action);
                if (Build.VERSION.SDK_INT >= 28) {
                    kveVar.c = kvb.a(action);
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    kveVar.e = kvc.a(action);
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    kveVar.f = kvd.a(action);
                }
                kveVar.b(kuy.a(action));
                e(kveVar.a());
                i4++;
                actionArr = actionArr3;
                length2 = i7;
            }
        }
        ArrayList<kvf> arrayList = new ArrayList();
        Bundle bundle9 = notification.extras.getBundle("android.car.EXTENSIONS");
        if (bundle9 != null && (bundle2 = bundle9.getBundle(str)) != null) {
            for (int i8 = 0; i8 < bundle2.size(); i8++) {
                Bundle bundle10 = bundle2.getBundle(Integer.toString(i8));
                Bundle bundle11 = bundle10.getBundle("extras");
                boolean z2 = bundle11 != null ? bundle11.getBoolean("android.support.allowGeneratedReplies", false) : false;
                int i9 = bundle10.getInt("icon");
                CharSequence charSequence = bundle10.getCharSequence(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_TITLE);
                PendingIntent pendingIntent2 = (PendingIntent) bundle10.getParcelable("actionIntent");
                Bundle bundle12 = bundle10.getBundle("extras");
                kxb[] kxbVarArrB = kws.b(kws.a(bundle10, "remoteInputs"));
                kws.b(kws.a(bundle10, "dataOnlyRemoteInputs"));
                arrayList.add(new kvf(i9 == 0 ? null : IconCompat.i(null, "", i9), charSequence, pendingIntent2, bundle12, kxbVarArrB, z2, bundle10.getInt("semanticAction"), bundle10.getBoolean("showsUserInterface"), false, false));
            }
        }
        if (!arrayList.isEmpty()) {
            for (kvf kvfVar : arrayList) {
                if (kvfVar != null) {
                    this.d.add(kvfVar);
                }
            }
        }
        String[] stringArray = notification.extras.getStringArray("android.people");
        if (stringArray != null && (stringArray.length) != 0) {
            for (String str2 : stringArray) {
                if (str2 != null && !str2.isEmpty()) {
                    this.Q.add(str2);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 28 && (parcelableArrayList = notification.extras.getParcelableArrayList("android.people.list")) != null && !parcelableArrayList.isEmpty()) {
            int size = parcelableArrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                f(kwy.b(oc$$ExternalSyntheticApiModelOutline0.m(parcelableArrayList.get(i10))));
            }
        }
        if (bundle3.containsKey("android.chronometerCountDown")) {
            b().putBoolean("android.chronometerCountDown", bundle3.getBoolean("android.chronometerCountDown"));
        }
        if (bundle3.containsKey("android.colorized")) {
            this.y = bundle3.getBoolean("android.colorized");
            this.z = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static CharSequence c(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        return charSequence.length() > 5120 ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void z(int i, boolean z) {
        if (z) {
            Notification notification = this.N;
            notification.flags = i | notification.flags;
        } else {
            Notification notification2 = this.N;
            notification2.flags = (~i) & notification2.flags;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Notification a() {
        Bundle bundle;
        kwr kwrVar = new kwr(this);
        kvq kvqVar = kwrVar.c;
        kwk kwkVar = kvqVar.o;
        if (kwkVar != null) {
            kwkVar.b(kwrVar);
        }
        Notification notificationBuild = kwrVar.b.build();
        if (kwkVar != null) {
            kvqVar.o.k();
        }
        if (kwkVar != null && (bundle = notificationBuild.extras) != null) {
            kwkVar.j(bundle);
        }
        return notificationBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Bundle b() {
        if (this.B == null) {
            this.B = new Bundle();
        }
        return this.B;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        this.b.add(new kvf(IconCompat.i(null, "", i), charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(kvf kvfVar) {
        this.b.add(kvfVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(kxa kxaVar) {
        if (kxaVar != null) {
            this.c.add(kxaVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(boolean z) {
        z(16, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(CharSequence charSequence) {
        this.f = c(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(CharSequence charSequence) {
        this.e = c(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(int i) {
        this.N.defaults = i;
        if ((i & 4) != 0) {
            this.N.flags |= 1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(PendingIntent pendingIntent) {
        this.N.deleteIntent = pendingIntent;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l() {
        this.K = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(Bitmap bitmap) throws Resources.NotFoundException {
        IconCompat iconCompatG;
        if (bitmap == null) {
            iconCompatG = null;
        } else {
            Context context = this.a;
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = context.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * dMin), (int) Math.ceil(bitmap.getHeight() * dMin), true);
                }
            }
            iconCompatG = IconCompat.g(bitmap);
        }
        this.i = iconCompatG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(int i, int i2, int i3) {
        this.N.ledARGB = i;
        this.N.ledOnMS = i2;
        this.N.ledOffMS = i3;
        int i4 = 0;
        if (this.N.ledOnMS != 0 && this.N.ledOffMS != 0) {
            i4 = 1;
        }
        Notification notification = this.N;
        notification.flags = i4 | (notification.flags & (-2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(boolean z) {
        z(2, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(boolean z) {
        z(8, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(int i, int i2, boolean z) {
        this.r = i;
        this.s = i2;
        this.t = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void r(int i) {
        this.N.icon = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void s(IconCompat iconCompat) {
        this.P = kzt.c(iconCompat, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void t(Uri uri) {
        this.N.sound = uri;
        this.N.audioStreamType = -1;
        AudioAttributes.Builder builderD = kvo.d(kvo.b(kvo.a(), 4), 5);
        this.N.audioAttributes = kvo.e(builderD);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void u(kwk kwkVar) {
        if (this.o != kwkVar) {
            this.o = kwkVar;
            if (kwkVar != null) {
                kwkVar.i(this);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void v(CharSequence charSequence) {
        this.p = c(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void w(CharSequence charSequence) {
        this.N.tickerText = c(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void x(long[] jArr) {
        this.N.vibrate = jArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void y(long j) {
        this.N.when = j;
    }

    public kvq(Context context, String str) {
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.m = true;
        this.x = false;
        this.C = 0;
        this.D = 0;
        this.G = 0;
        this.K = 0;
        Notification notification = new Notification();
        this.N = notification;
        this.a = context;
        this.F = str;
        notification.when = System.currentTimeMillis();
        this.N.audioStreamType = -1;
        this.l = 0;
        this.Q = new ArrayList();
        this.L = true;
    }
}

package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ni extends MenuInflater {
    static final Class[] a;
    static final Class[] b;
    final Object[] c;
    final Object[] d;
    final Context e;
    public Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Class[] clsArr = {Context.class};
        a = clsArr;
        b = clsArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ni(Context context) {
        super(context);
        this.e = context;
        Object[] objArr = {context};
        this.c = objArr;
        this.d = objArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:89:0x0220 */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        int i;
        XmlPullParser xmlPullParser2;
        nh nhVar = new nh(this, menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(String.valueOf(name)));
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            boolean z3 = z2;
            if (eventType == i) {
                if (z2) {
                    xmlPullParser2 = xmlPullParser;
                } else {
                    String name2 = xmlPullParser.getName();
                    if (name2.equals("group")) {
                        TypedArray typedArrayObtainStyledAttributes = nhVar.F.e.obtainStyledAttributes(attributeSet, kt.r);
                        nhVar.b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        nhVar.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        nhVar.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        nhVar.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        nhVar.f = typedArrayObtainStyledAttributes.getBoolean(i, true);
                        nhVar.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        ni niVar = nhVar.F;
                        yx yxVarK = yx.k(niVar.e, attributeSet, kt.s);
                        nhVar.i = yxVarK.f(i, 0);
                        nhVar.j = ((char) yxVarK.c(6, nhVar.d)) | (yxVarK.c(5, nhVar.c) & (-65536));
                        nhVar.k = yxVarK.m(7);
                        nhVar.l = yxVarK.m(8);
                        nhVar.m = yxVarK.f(0, 0);
                        nhVar.n = nh.e(yxVarK.n(9));
                        nhVar.o = yxVarK.c(16, 4096);
                        nhVar.p = nh.e(yxVarK.n(10));
                        nhVar.q = yxVarK.c(20, 4096);
                        if (yxVarK.q(11)) {
                            nhVar.r = yxVarK.p(11, false) ? 1 : 0;
                        } else {
                            nhVar.r = nhVar.e;
                        }
                        nhVar.s = yxVarK.p(3, false);
                        nhVar.t = yxVarK.p(4, nhVar.f);
                        nhVar.u = yxVarK.p(1, nhVar.g);
                        nhVar.v = yxVarK.c(21, -1);
                        nhVar.z = yxVarK.n(12);
                        nhVar.w = yxVarK.f(13, 0);
                        nhVar.x = yxVarK.n(15);
                        nhVar.y = yxVarK.n(14);
                        String str2 = nhVar.y;
                        if (str2 == null) {
                            nhVar.A = null;
                            nhVar.B = yxVarK.m(17);
                            nhVar.C = yxVarK.m(22);
                            if (yxVarK.q(19)) {
                                nhVar.E = th.a(yxVarK.c(19, -1), nhVar.E);
                            } else {
                                nhVar.E = null;
                            }
                            if (yxVarK.q(18)) {
                                nhVar.D = yxVarK.g(18);
                            } else {
                                nhVar.D = null;
                            }
                            yxVarK.o();
                            nhVar.h = false;
                        } else if (nhVar.w == 0 && nhVar.x == null) {
                            nhVar.A = (lco) nhVar.b(str2, b, niVar.d);
                            nhVar.B = yxVarK.m(17);
                            nhVar.C = yxVarK.m(22);
                            if (yxVarK.q(19)) {
                            }
                            if (yxVarK.q(18)) {
                            }
                            yxVarK.o();
                            nhVar.h = false;
                        } else {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            nhVar.A = null;
                            nhVar.B = yxVarK.m(17);
                            nhVar.C = yxVarK.m(22);
                            if (yxVarK.q(19)) {
                            }
                            if (yxVarK.q(18)) {
                            }
                            yxVarK.o();
                            nhVar.h = false;
                        }
                    } else if (name2.equals("menu")) {
                        xmlPullParser2 = xmlPullParser;
                        b(xmlPullParser2, attributeSet, nhVar.a());
                        z3 = false;
                    } else {
                        xmlPullParser2 = xmlPullParser;
                        str = name2;
                    }
                    xmlPullParser2 = xmlPullParser;
                    z3 = false;
                }
                z3 = true;
            } else if (eventType != 3) {
                xmlPullParser2 = xmlPullParser;
            } else {
                String name3 = xmlPullParser.getName();
                if (!z2) {
                    z3 = false;
                } else if (name3.equals(str)) {
                    xmlPullParser2 = xmlPullParser;
                    str = null;
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (name3.equals("group")) {
                    nhVar.c();
                    z3 = z3;
                } else if (name3.equals("item")) {
                    z3 = z3;
                    if (!nhVar.h) {
                        lco lcoVar = nhVar.A;
                        if (lcoVar == null || !lcoVar.hasSubMenu()) {
                            nhVar.h = true;
                            nhVar.d(nhVar.a.add(nhVar.b, nhVar.i, nhVar.j, nhVar.k));
                            z3 = z3;
                        } else {
                            nhVar.a();
                            z3 = z3;
                        }
                    }
                } else {
                    z3 = z3;
                    if (name3.equals("menu")) {
                        xmlPullParser2 = xmlPullParser;
                        z = true;
                    }
                }
                xmlPullParser2 = xmlPullParser;
            }
            eventType = xmlPullParser2.next();
            i = 2;
            z = z;
            z2 = z3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof kzv)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.e.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof oc) {
                    oc ocVar = (oc) menu;
                    if (!ocVar.h) {
                        ocVar.s();
                        z = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } finally {
            if (z) {
                ((oc) menu).r();
            }
            if (layout != null) {
                layout.close();
            }
        }
    }
}

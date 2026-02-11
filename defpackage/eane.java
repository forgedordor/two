package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class eane {
    public a[] addressComponents;
    public String businessStatus;
    public Boolean curbsidePickup;
    public d currentOpeningHours;
    public Boolean delivery;
    public Boolean dineIn;
    public b editorialSummary;
    public String formattedAddress;
    public c geometry;
    private String icon;
    public String iconBackgroundColor;
    public String iconMaskBaseUri;
    public String internationalPhoneNumber;
    public String name;
    public d openingHours;
    public e[] photos;
    public String placeId;
    public f plusCode;
    public Integer priceLevel;
    public Double rating;
    public Boolean reservable;
    public d[] secondaryOpeningHours;
    public Boolean servesBeer;
    public Boolean servesBreakfast;
    private Boolean servesBrunch;
    public Boolean servesDinner;
    public Boolean servesLunch;
    public Boolean servesVegetarianFood;
    public Boolean servesWine;
    public Boolean takeout;
    private String[] types;
    public Integer userRatingsTotal;
    public Integer utcOffset;
    public String website;
    public Boolean wheelchairAccessibleEntrance;

    /* compiled from: PG */
    class a {
        public String longName;
        public String shortName;
        public String[] types;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        a() {
        }
    }

    /* compiled from: PG */
    class b {
        public String language;
        public String overview;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        b() {
        }
    }

    /* compiled from: PG */
    class c {
        public a location;
        public b viewport;

        /* compiled from: PG */
        class a {
            public Double lat;
            public Double lng;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            a() {
            }
        }

        /* compiled from: PG */
        class b {
            public a northeast;
            public a southwest;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            b() {
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        c() {
        }
    }

    /* compiled from: PG */
    class d {
        public a[] periods;
        public b[] specialDays;
        public String type;
        public String[] weekdayText;

        /* compiled from: PG */
        class a {
            public c close;
            public c open;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            a() {
            }
        }

        /* compiled from: PG */
        class b {
            public String date;
            public Boolean exceptionalHours;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            b() {
            }
        }

        /* compiled from: PG */
        class c {
            public String date;
            public Integer day;
            public String time;
            public Boolean truncated;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            c() {
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        d() {
        }
    }

    /* compiled from: PG */
    class e {
        public Integer height;
        public String[] htmlAttributions;
        public String photoReference;
        public Integer width;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        e() {
        }
    }

    /* compiled from: PG */
    class f {
        public String compoundCode;
        public String globalCode;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        f() {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    eane() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ekgb a() {
        String[] strArr = this.types;
        if (strArr != null) {
            return ekgb.p(strArr);
        }
        int i = ekgb.d;
        return ekoe.a;
    }
}

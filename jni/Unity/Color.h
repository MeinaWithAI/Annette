#pragma once

#define _USE_MATH_DEFINES
#include <math.h>
#include <cstring>

struct Color
{
    union
    {
        struct
        {
            float r;
            float g;
            float b;
            float a;
        };
        float data[4];
    };

    inline Color();
    inline Color(float r, float g, float b, float a);
    
static inline Color classic();
static inline Color defaultRock();
static inline Color defaultDust();
static inline Color defaultLeaves();
static inline Color red();
static inline Color green();
static inline Color blue();
static inline Color white();
static inline Color black();
static inline Color purpleSense();
static inline Color yellow();
static inline Color magenta();
static inline Color gray();
static inline Color cyan();
static inline Color clear();
static inline Color orange();
static inline Color pink();
static inline Color brown();
static inline Color violet();
static inline Color indigo();
static inline Color teal();
static inline Color olive();
static inline Color tan();
static inline Color gold();
static inline Color silver();
static inline Color peach();
static inline Color charcoal();
static inline Color lime();
static inline Color mint();
static inline Color coral();
static inline Color lavender();
static inline Color amber();
static inline Color aqua();
static inline Color beige();
static inline Color chartreuse();
static inline Color chocolate();
static inline Color copper();
static inline Color crimson();
static inline Color darkgreen();
static inline Color emerald();
static inline Color fuchsia();
static inline Color hotpink();
static inline Color ivory();
static inline Color jade();
static inline Color lavenderblush();
static inline Color lemonchiffon();
static inline Color lightblue();
static inline Color lightcoral();
static inline Color lightgoldenrodyellow();
static inline Color lightgreen();
static inline Color lightpink();
static inline Color lightsalmon();
static inline Color limegreen();
static inline Color mediumblue();
static inline Color mediumorchid();
static inline Color mediumseagreen();
static inline Color midnightblue();
static inline Color mintcream();
static inline Color mistyrose();
static inline Color navajowhite();
static inline Color olivedrab();
static inline Color orangered();
static inline Color papayawhip();
static inline Color peachpuff();
static inline Color peru();
static inline Color plum();
static inline Color powderblue();
static inline Color rebeccapurple();
static inline Color rosybrown();
static inline Color royalblue();
static inline Color seashell();
static inline Color sienna();
static inline Color skyblue();
static inline Color slateblue();
static inline Color slategray();
static inline Color snow();
static inline Color springgreen();
static inline Color steelblue();
static inline Color tomato();
static inline Color turquoise();
static inline Color violetred();
static inline Color wheat();
static inline Color yellowgreen();
    
    static Color Black(float a = 255){ return Color(0, 0, 0, a); }
    static Color White(float a = 255){ return Color(255 , 255 , 255, a); }
    static Color Red(float a = 255){ return Color(255 , 0 , 0, a); }
    static Color Green(float a = 255){ return Color(0 , 255 , 0, a); }
    static Color Blue(float a = 255){ return Color(0 , 0 , 255, a); }
    static Color Yellow(float a = 255){ return Color(255 , 255 , 0, a); }
    static Color Cyan(float a = 255){ return Color(0 , 255 , 255, a); }
    static Color Magenta(float a = 255){ return Color(255 , 0 , 255, a); }
};

Color::Color() : r(0), g(0), b(0), a(0) {}
Color::Color(float rr, float gg, float bb, float aa) : r(rr), g(gg), b(bb), a(aa) {}

Color Color::classic() { return Color(0.09019608,0.15686275,0.45882356,1); }
Color Color::defaultRock() { return Color(0.5803922,0.533333361,0.435294122,1); }
Color Color::defaultDust() { return Color(0.5058824,0.435294122,0.2901961,1); }
Color Color::defaultLeaves() { return Color(0.05882353,0.384313732,0.41568628,1); }    
Color Color::red() { return Color(1,0,0,1); }
Color Color::green() { return Color(0,1,0,1); }
Color Color::blue() { return Color(0,0,1,1); }
Color Color::white() { return Color(1,1,1,1); }
Color Color::black() { return Color(0,0,0,1); }
Color Color::purpleSense() { return Color(0.6039215, 0.0705882, 0.7019607, 1); }
Color Color::yellow() { return Color(1,0.921569,0.0156863,1); }
Color Color::magenta() { return Color(1,0,1,1); }
Color Color::gray() { return Color(0.5,0.5,0.5,1); }
Color Color::cyan() { return Color(0,1,1,1); }
Color Color::clear() { return Color(0,0,0,0.5); }
Color Color::orange() { return Color(1, 0.6470588, 0, 1); }  // Orange
Color Color::pink() { return Color(1, 0.4117647, 0.7058824, 1); }  // Pink
Color Color::brown() { return Color(0.6470588, 0.1647059, 0.1647059, 1); }  // Brown
Color Color::violet() { return Color(0.9333333, 0.5098039, 0.9333333, 1); }  // Violet
Color Color::indigo() { return Color(0.2941176, 0, 0.5098039, 1); }  // Indigo
Color Color::teal() { return Color(0, 0.5019608, 0.5019608, 1); }  // Teal
Color Color::olive() { return Color(0.5019608, 0.5019608, 0, 1); }  // Olive
Color Color::tan() { return Color(0.8235294, 0.7058824, 0.5490196, 1); }  // Tan
Color Color::gold() { return Color(1, 0.8431373, 0, 1); }  // Gold
Color Color::silver() { return Color(0.7529412, 0.7529412, 0.7529412, 1); }  // Silver
Color Color::peach() { return Color(1, 0.8549019, 0.7254902, 1); }  // Peach
Color Color::charcoal() { return Color(0.4117647, 0.4117647, 0.4117647, 1); }  // Charcoal
Color Color::lime() { return Color(0.7490196, 1, 0, 1); }  // Lime
Color Color::mint() { return Color(0.6666667, 1, 0.6784314, 1); }  // Mint
Color Color::coral() { return Color(1, 0.4980392, 0.3137255, 1); }  // Coral
Color Color::lavender() { return Color(0.9019608, 0.9019608, 0.9803922, 1); }  // Lavender
Color Color::amber() { return Color(1, 0.7490196, 0, 1); }
Color Color::aqua() { return Color(0, 1, 1, 1); }
Color Color::beige() { return Color(0.9607843, 0.9607843, 0.8627451, 1); }
Color Color::chartreuse() { return Color(0.4980392, 1, 0, 1); }
Color Color::chocolate() { return Color(0.8235294, 0.4117647, 0.1176471, 1); }
Color Color::copper() { return Color(0.7215686, 0.4745098, 0.2000000, 1); }
Color Color::crimson() { return Color(0.8627451, 0.0784314, 0.2352941, 1); }
Color Color::darkgreen() { return Color(0, 0.3921569, 0, 1); }
Color Color::emerald() { return Color(0.1254902, 0.6980392, 0.6666667, 1); }
Color Color::fuchsia() { return Color(1, 0, 1, 1); }
Color Color::hotpink() { return Color(1, 0.4117647, 0.7058824, 1); }
Color Color::ivory() { return Color(1, 1, 0.9411765, 1); }
Color Color::jade() { return Color(0.0, 0.6666667, 0.4196078, 1); }
Color Color::lavenderblush() { return Color(1, 0.9411765, 0.9607843, 1); }
Color Color::lemonchiffon() { return Color(1, 0.9803922, 0.8039216, 1); }
Color Color::lightblue() { return Color(0.6784314, 0.8470588, 0.9019608, 1); }
Color Color::lightcoral() { return Color(1, 0.4470588, 0.4372549, 1); }
Color Color::lightgoldenrodyellow() { return Color(0.9803922, 0.9803922, 0.8235294, 1); }
Color Color::lightgreen() { return Color(0.5647059, 0.9333333, 0.5647059, 1); }
Color Color::lightpink() { return Color(1, 0.7137255, 0.7568627, 1); }
Color Color::lightsalmon() { return Color(1, 0.627451, 0.4784314, 1); }
Color Color::limegreen() { return Color(0.1960784, 0.8039216, 0.1960784, 1); }
Color Color::mediumblue() { return Color(0, 0, 0.8039216, 1); }
Color Color::mediumorchid() { return Color(0.7294118, 0.3333333, 0.827451, 1); }
Color Color::mediumseagreen() { return Color(0.2352941, 0.7019608, 0.4431373, 1); }
Color Color::midnightblue() { return Color(0.0980392, 0.0980392, 0.4392157, 1); }
Color Color::mintcream() { return Color(0.9607843, 1, 0.9803922, 1); }
Color Color::mistyrose() { return Color(1, 0.8941176, 0.8823529, 1); }
Color Color::navajowhite() { return Color(1, 0.8705882, 0.6784314, 1); }
Color Color::olivedrab() { return Color(0.4196078, 0.5568627, 0.1372549, 1); }
Color Color::orangered() { return Color(1, 0.2705882, 0, 1); }
Color Color::papayawhip() { return Color(1, 0.9372549, 0.8352941, 1); }
Color Color::peachpuff() { return Color(1, 0.8549019, 0.7254902, 1); }
Color Color::peru() { return Color(0.8039216, 0.5215687, 0.2470588, 1); }
Color Color::plum() { return Color(0.8666667, 0.627451, 0.8666667, 1); }
Color Color::powderblue() { return Color(0.6901961, 0.8784314, 0.9019608, 1); }
Color Color::rebeccapurple() { return Color(0.4039216, 0.1960784, 0.6941176, 1); }
Color Color::rosybrown() { return Color(0.7372549, 0.5607843, 0.5607843, 1); }
Color Color::royalblue() { return Color(0.2549019, 0.4117647, 0.8823529, 1); }
Color Color::seashell() { return Color(1, 0.9607843, 0.9333333, 1); }
Color Color::sienna() { return Color(0.627451, 0.3215686, 0.1764706, 1); }
Color Color::skyblue() { return Color(0.5294118, 0.8078431, 0.9215686, 1); }
Color Color::slateblue() { return Color(0.4156863, 0.3529412, 0.8039216, 1); }
Color Color::slategray() { return Color(0.4392157, 0.5019608, 0.5647059, 1); }
Color Color::snow() { return Color(1, 0.9803922, 0.9803922, 1); }
Color Color::springgreen() { return Color(0.0000000, 1, 0.4980392, 1); }
Color Color::steelblue() { return Color(0.2745098, 0.5098039, 0.7058824, 1); }
Color Color::tomato() { return Color(1, 0.3882353, 0.2784314, 1); }
Color Color::turquoise() { return Color(0.2509804, 0.8784314, 0.8156863, 1); }
Color Color::violetred() { return Color(0.8156863, 0.1254902, 0.5647059, 1); }
Color Color::wheat() { return Color(0.9607843, 0.8705882, 0.7019608, 1); }
Color Color::yellowgreen() { return Color(0.6039216, 0.8039216, 0.1960784, 1); }

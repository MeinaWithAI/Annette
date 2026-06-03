#include <list>
#include <vector>
#include <string.h>
#include <string>
#include <pthread.h>
#include <cstring>
#include <jni.h>
#include <unistd.h>
#include <fstream>
#include <iostream>
#include <dlfcn.h>
#include <chrono>
#include <iomanip>
#include <random>
#include <thread>
#include <sstream>
#include <ctime>
#include <cstdlib>
#include <cmath>
#include <stdlib.h>
#include <deque>
#include <sys/stat.h>
#include <unordered_map>
#include "Includes/Logger.h"
#include "Includes/obfuscate.h"
#include "Includes/Chams.h"
#include "Includes/Utils.h"
#include "Unity/Vector2.h"
#include "Unity/Vector3.h"
#include "Unity/Vector4.hpp"
#include "Unity/Rect.h"
#include "Unity/Color.h"
#include "Unity/MonoString.h"
#include "Unity/Strings.h"
#include "Unity/Quaternion.hpp"
#include "Unity/Keycodes.h"
#include "KittyMemory/MemoryPatch.h"
#include "Menu.h"
#include "Includes/Macros.h"
#include "PoisonModzDraw.h"
PoisonModzEsp es;
#define targetLibName OBFUSCATE("libil2cpp.so")
bool chams, shading, wireframe, glow, outline, rainbow = false;
struct MacroBotInput {
    uint32_t frame;
    uint8_t action; // 0=Jump, 1=Dive, 2=Left, 3=Right, 4=Hoverboard
};
struct MacroBotSnapshot {
    uint32_t frame;
    Vector3 position;
    Quaternion rotation;
};
static std::vector<MacroBotInput> MacroBotInputs;
static std::vector<MacroBotSnapshot> MacroBotSnapshots;
static uint32_t MacroBotFrameCounter = 0;
static uint32_t MacroBotTotalFrames = 0;
static size_t MacroBotPlaybackInputIdx = 0;
static size_t MacroBotPlaybackSnapIdx = 0;
static bool wasRecordingLastFrame = false;
static bool wasPlayingLastFrame  = false;
static double lastElapsedRunTime  = 0.0;
static int MacroBotRecordedSeed = 0;
static const float MacroBotFixedDt = 1.0f / 60.0f;
static float MacroBotDriftAmount = 0.0f;
static const uint32_t SNAPSHOT_INTERVAL = 1;
static bool MacroBotSaveRequested = false;
static bool MacroBotLoadRequested = false;
static bool MacroBotClearRequested = false;
static bool MacroBotPendingInput[5] = {};
static MacroBotSnapshot MacroBotCurrentSnap = {};
// ─── Render Mode ───
static bool MacrobotRenderMode = false;
static uint32_t MacroBotRenderFrameIndex = 0;
static bool MacroBotRenderComplete = false;
static bool MacroBotRenderRequested = false;
static char MacroBotActiveRenderDir[512] = "";
float Distance(Vector3 a, Vector3 b) {
    float dx = a.X - b.X;
    float dy = a.Y - b.Y;
    float dz = a.Z - b.Z;
    return sqrtf(dx*dx + dy*dy + dz*dz);
}
Vector3 Normalize(Vector3 v) {
    float len = sqrtf(v.X*v.X + v.Y*v.Y + v.Z*v.Z);
    if (len <= 0.0001f) return Vector3(0,0,0);
    return Vector3(v.X/len, v.Y/len, v.Z/len);
}
Vector3 Lerp(Vector3 a, Vector3 b, float t) {
    return Vector3(
        a.X + (b.X - a.X) * t,
        a.Y + (b.Y - a.Y) * t,
        a.Z + (b.Z - a.Z) * t
    );
}
struct ImpactFrameState;
struct Il2CppArray
{
    void* klass;
    void* monitor;
    void* bounds;
    size_t max_length;
};
struct Il2CppString
{
    void* klass;
    void* monitor;
    int length;
    uint16_t chars[1];
};
struct DeathCause {
    int Type;
    int HorizontalImpact;    
    int VerticalImpact;      
    void* EntityType;          
    void* Block;         
    bool WasStumbling;     
    void* DeathAnimation;
};
enum GestureInputType
{
    None = 0,
    Up = 1,
    Down = 2,
    Left = 3,
    Right = 4,
    SingleTap = 5,
    DelayedSingleTap = 6,
    DoubleTap = 7
};
enum City {
    CITY_MARRAKESH,
    CITY_SEOUL,
    CITY_AMSTERDAM,
    CITY_BARCELONA,
    CITY_BERLIN,
    CITY_COPENHAGEN,
    CITY_COPENHAGEN_VIKING,
    CITY_COPENHAGEN_SUPERRUNNER,
    CITY_MONACO,
    CITY_ZURICH,
    CITY_MIAMI,
    CITY_MOSCOW,
    CITY_RIO,
    CITY_SAN_FRANCISCO,
    CITY_SYDNEY,
    CITY_THE_NORTH_POLE,
    CITY_TOKYO,
    CITY_BALI,
    CITY_ARABIA,
    CITY_BANGKOK,
    CITY_BUENOS_AIRES,
    CITY_CAIRO,
    CITY_CHICAGO,
    CITY_HAWAII,
    CITY_HONG_KONG,
    CITY_ICELAND,
    CITY_PERU,
    CITY_BEIJING,
    CITY_HOUSTON,
    CITY_ST_PETERSBURG,
    CITY_EDINBURGH,
    CITY_LITTLE_ROCK,
    CITY_MIAMI_NFL,
    CITY_CAMBRIDGE_HALLOWEEN,
    CITY_SEATTLE,
    CITY_SPACE_STATION,
    CITY_JOURNEY_TO_THE_EAST,
    CITY_OXFORD,
    CITY_MUMBAI,
    CITY_NEW_YORK,
    CITY_NEW_YORK_PLAY2PLANT,
    CITY_PARIS,
    CITY_CHANGAN,
    CITY_VENICE_BEACH,
    CITY_LAS_VEGAS,
    CITY_MEXICO_CITY,
    CITY_VANCOUVER_SPRING,
    CITY_VANCOUVER_AUTUMN,
    CITY_LUNAR_NEW_YEAR,
    CITY_SUBWAY_CITY,
    CITY_GREECE,
    CITY_SHENZHEN
};
const char* GetCityName(City city) {
    switch (city) {
        case CITY_MARRAKESH: return "marrakesh";
        case CITY_SEOUL: return "seoul";
        case CITY_AMSTERDAM: return "amsterdam";
        case CITY_BARCELONA: return "barcelona";
        case CITY_BERLIN: return "berlin";
        case CITY_COPENHAGEN: return "copenhagen";
        case CITY_COPENHAGEN_VIKING: return "copenhagenviking";
        case CITY_COPENHAGEN_SUPERRUNNER: return "copenhagensuperrunner";
        case CITY_MONACO: return "monaco";
        case CITY_ZURICH: return "zurich";
        case CITY_MIAMI: return "miami";
        case CITY_MOSCOW: return "moscow";
        case CITY_RIO: return "rio";
        case CITY_SAN_FRANCISCO: return "sanFrancisco";
        case CITY_SYDNEY: return "sydney";
        case CITY_THE_NORTH_POLE: return "theNorthPole";
        case CITY_TOKYO: return "tokyo";
        case CITY_BALI: return "bali";
        case CITY_ARABIA: return "arabia";
        case CITY_BANGKOK: return "bangkok";
        case CITY_BUENOS_AIRES: return "buenosAires";
        case CITY_CAIRO: return "cairo";
        case CITY_CHICAGO: return "chicago";
        case CITY_HAWAII: return "hawaii";
        case CITY_HONG_KONG: return "hongKong";
        case CITY_ICELAND: return "iceland";
        case CITY_PERU: return "peru";
        case CITY_BEIJING: return "beijing";
        case CITY_HOUSTON: return "houston";
        case CITY_ST_PETERSBURG: return "stPetersburg";
        case CITY_EDINBURGH: return "edinburgh";
        case CITY_LITTLE_ROCK: return "littleRock";
        case CITY_MIAMI_NFL: return "miaminfl";
        case CITY_CAMBRIDGE_HALLOWEEN: return "cambridgehalloween";
        case CITY_SEATTLE: return "seattle";
        case CITY_SPACE_STATION: return "spaceStation";
        case CITY_JOURNEY_TO_THE_EAST: return "journeytotheEast";
        case CITY_OXFORD: return "oxford";
        case CITY_MUMBAI: return "mumbai";
        case CITY_NEW_YORK: return "newYork";
        case CITY_NEW_YORK_PLAY2PLANT: return "newyorkplay2plant";
        case CITY_PARIS: return "paris";
        case CITY_CHANGAN: return "changan";
        case CITY_VENICE_BEACH: return "veniceBeach";
        case CITY_LAS_VEGAS: return "lasVegas";
        case CITY_MEXICO_CITY: return "mexicocity";
        case CITY_VANCOUVER_SPRING: return "vancouverspring";
        case CITY_VANCOUVER_AUTUMN: return "vancouverautumn";
        case CITY_LUNAR_NEW_YEAR: return "lunarnewyear";
        case CITY_SUBWAY_CITY: return "subwaycity";
        case CITY_GREECE: return "greece";
        case CITY_SHENZHEN: return "shenzhen";
        default: return "tokyo";
    }
}
const char* GetCityMusicKey(City city) {
    switch (city) {
        case CITY_MARRAKESH: return "music_marrakesh";
        case CITY_SEOUL: return "music_generic";
        case CITY_AMSTERDAM: return "music_generic";
        case CITY_BARCELONA: return "music_barcelona";
        case CITY_BERLIN: return "music_berlin";
        case CITY_COPENHAGEN: return "music_copenhagen_orchestral";
        case CITY_COPENHAGEN_VIKING: return "music_copenhagen_viking";
        case CITY_COPENHAGEN_SUPERRUNNER: return "music_copenhagen_super_runner";
        case CITY_MONACO: return "music_monaco";
        case CITY_ZURICH: return "music_generic";
        case CITY_MIAMI: return "music_miami";
        case CITY_MOSCOW: return "music_generic";
        case CITY_RIO: return "music_rio";
        case CITY_SAN_FRANCISCO: return "music_san_francisco_pride";
        case CITY_SYDNEY: return "music_generic";
        case CITY_THE_NORTH_POLE: return "music_the_north_pole";
        case CITY_TOKYO: return "music_tokyo";
        case CITY_BALI: return "music_bali";
        case CITY_ARABIA: return "music_generic";
        case CITY_BANGKOK: return "music_generic";
        case CITY_BUENOS_AIRES: return "music_buenos_aires";
        case CITY_CAIRO: return "music_cairo";
        case CITY_CHICAGO: return "music_generic";
        case CITY_HAWAII: return "music_hawaii";
        case CITY_HONG_KONG: return "music_hong_kong";
        case CITY_ICELAND: return "music_iceland";
        case CITY_PERU: return "music_peru";
        case CITY_BEIJING: return "music_generic";
        case CITY_HOUSTON: return "music_houston";
        case CITY_ST_PETERSBURG: return "music_st_petersburg";
        case CITY_EDINBURGH: return "music_edinburgh";
        case CITY_LITTLE_ROCK: return "music_generic";
        case CITY_MIAMI_NFL: return "music_miami";
        case CITY_CAMBRIDGE_HALLOWEEN: return "music_cambridge_halloween";
        case CITY_SEATTLE: return "music_seattle";
        case CITY_SPACE_STATION: return "music_space_station";
        case CITY_JOURNEY_TO_THE_EAST: return "music_journey_to_the_east";
        case CITY_OXFORD: return "music_oxford";
        case CITY_MUMBAI: return "music_mumbai";
        case CITY_NEW_YORK: return "music_new_york";
        case CITY_NEW_YORK_PLAY2PLANT: return "music_new_york";
        case CITY_PARIS: return "music_paris";
        case CITY_CHANGAN: return "music_changan";
        case CITY_VENICE_BEACH: return "music_venice_beach";
        case CITY_LAS_VEGAS: return "music_las_vegas";
        case CITY_MEXICO_CITY: return "music_generic";
        case CITY_VANCOUVER_SPRING: return "music_vancouver_spring";
        case CITY_VANCOUVER_AUTUMN: return "music_vancouver_autumn";
        case CITY_LUNAR_NEW_YEAR: return "music_lunar_new_year";
        case CITY_SUBWAY_CITY: return "music_subway_city";
        case CITY_GREECE: return "music_greece";
        case CITY_SHENZHEN: return "music_shenzhen";
        default: return "music_tokyo";
    }
}
struct BendSize {
    float xAngle,yAngle;
};
Vector3 Quaternion_Forward(Quaternion q) {
    return Vector3(
        2 * (q.X * q.Z + q.W * q.Y),
        2 * (q.Y * q.Z - q.W * q.X),
        1 - 2 * (q.X * q.X + q.Y * q.Y)
    );
}
Vector3 Quaternion_Right(Quaternion q) {
    return Vector3(
        1 - 2 * (q.Y * q.Y + q.Z * q.Z),
        2 * (q.X * q.Y + q.W * q.Z),
        2 * (q.X * q.Z - q.W * q.Y)
    );
}
#define TouchPhase_Began     0
#define TouchPhase_Moved     1
#define TouchPhase_Stationary 2
#define TouchPhase_Ended     3
#define TouchPhase_Canceled  4
struct Touch {
    int m_FingerId;
    Vector2 m_Position;
    Vector2 m_RawPosition;
    Vector2 m_PositionDelta;
    float m_TimeDelta;
    int m_TapCount;
    int m_Phase;
    int m_Type;
    float m_Pressure;
    float m_maximumPossiblePressure;
    float m_Radius;
    float m_RadiusVariance;
    float m_AltitudeAngle;
    float m_AzimuthAngle;
};
struct QuaternionManual {
    float x;
    float y;
    float z;
    float w;
};
struct Vector3Manual {
    float x;
    float y;
    float z;
};
void (*SetMaterials)(void *instance, void* material);
void (*SetRenderersEnabled)(void *instance, bool value);
void (*ResetMaterials)(void *instance);
void (*Kill)(void *instance, DeathCause cause);
DeathCause (*get_LastDeathCause)(void* instance);
void *(*get_transform)(void *component);
void (*set_localScale)(void *transform, Vector4);
Vector3(*get_localScale)(void* transform);
Quaternion (*get_rotation)(void*);
Vector3(*get_position)(void* transform);
void (*set_rotation)(void *transform, Quaternion value);
void (*set_rotationManual)(void *transform, QuaternionManual value);
void (*set_localPosition)(void *transform, Vector3 value);
void (*set_localPositionManual)(void *transform, Vector3Manual value);
void (*RotateXYZ)(void *transform, float xAngle, float yAngle, float zAngle);
void (*Teleport)(void *instance, Vector3 value);
void *THIS_OPT = NULL;
void *OPT_ENTITY(void *inst) {
    THIS_OPT = inst;
    return THIS_OPT;
}
Quaternion Quaternion_Slerp(Quaternion a, Quaternion b, float t)
{
    if (t < 0.0f) t = 0.0f;
    if (t > 1.0f) t = 1.0f;
    float dot =
        a.X * b.X +
        a.Y * b.Y +
        a.Z * b.Z +
        a.W * b.W;
    if (dot < 0.0f)
    {
        b.X = -b.X;
        b.Y = -b.Y;
        b.Z = -b.Z;
        b.W = -b.W;
        dot = -dot;
    }
    const float DOT_THRESHOLD = 0.9995f;
    if (dot > DOT_THRESHOLD)
    {
        Quaternion result;
        result.X = a.X + t * (b.X - a.X);
        result.Y = a.Y + t * (b.Y - a.Y);
        result.Z = a.Z + t * (b.Z - a.Z);
        result.W = a.W + t * (b.W - a.W);
        float mag = sqrtf(
            result.X * result.X +
            result.Y * result.Y +
            result.Z * result.Z +
            result.W * result.W);
        result.X /= mag;
        result.Y /= mag;
        result.Z /= mag;
        result.W /= mag;
        return result;
    }
    float theta_0 = acosf(dot);
    float theta = theta_0 * t;
    float sin_theta = sinf(theta);
    float sin_theta_0 = sinf(theta_0);
    float s0 = cosf(theta) - dot * sin_theta / sin_theta_0;
    float s1 = sin_theta / sin_theta_0;
    Quaternion result;
    result.X = (s0 * a.X) + (s1 * b.X);
    result.Y = (s0 * a.Y) + (s1 * b.Y);
    result.Z = (s0 * a.Z) + (s1 * b.Z);
    result.W = (s0 * a.W) + (s1 * b.W);
    return result;
}
void (*SetAnimationSpeed)(void *instance, float value);
void (*SpawnPogostick)(void *_player);
void (*SpawnHoverboard)(void *_player);
void (*SpawnMagnet)(void *_player);
void (*SpawnJetPack)(void *_player);
void (*SpawnSuperSneakers)(void *_player);
void (*SpawnMystery)(void *_player);
void (*SpawnDoubleScore)(void *_player);
void (*MagnetPickedup) (void* _this, int value);
void (*JetpackPickedup) (void* _this, int value);
void (*SneakersPickedup) (void* _this, int value);
void (*DoubleScorePickedup) (void* _this, int value);
void (*HoverboardPickedup) (void* _this, int value);
void (*PogostickPickedup) (void* _this, int value);
void (*MysteryPowerupPickedup) (void* _this, int value);
void (*SyboInput_OnGestureInput)(void* instance, int swipeDir);
void (*LoadCityAsync)(void* instance, monoString *value);
void (*PrepareRoute)(void* instance);
bool (*Jump)(void* instance);
bool (*Dive)(void* instance);
bool (*ChangeLane)(void* instance, int value);
void (*WordHuntLetterPickedUp)(void *instance);
void (*set_targetFrameRate)(int value);
void (*StartRun)(void *instance);
int (*get_TotalCoins)(void* instance);
void (*UpdateMainMenu)();
void* (*GetActiveSlice)(void* instance, monoString* value);
void (*HideSlice)(void* instance, void* slice, void* transition, void* onClosed);
bool (*get_IsActive)(void* instance);
void (*set_RenderingPath)(void *instance, int value);
void (*SetBend)(void *instance, BendSize value);
void (*SetOrthographic)(void *_player, bool value);
void (*SetOrthographicSize)(void *_player, float value);
void (*SetNearClipPlane)(void *_player, float value);
void (*SetFarClipPlane)(void *_player, float value);
void (*ResetAspect)(void *instance);
void (*SetAspect)(void *instance, float value);
float (*GetAspect)(void *instance);
void (*SetFog) (bool value);
void (*SetFogColor) (Color value);
void (*SetEDistance) (float value);
void (*SetSDistance) (float value);
void (*set_Skybox)(void *instance) = nullptr;
void (*set_Color)(void *instance, Color value) = nullptr;
void (*PlayReviveEffect)(void *player);
void (*Method_PlaySpeedStripes)(void *player);
void (*Method_StopSpeedStripes)(void *player);
void (*set_startSize)(void *instance, float value);
void (*set_startColor)(void *instance, Color value);
void (*set_pitch)(void *instance, float value);
float (*get_deltaTime)(void *instance);
float (*get_unscaledDeltaTime)(void *instance);
void (*set_timescale)(float value);
void (*Noclip)(void *instance, bool value);
void (*set_radius)(void *instance, float value);
void (*ReviveWithKeysMethod)(void* instance);
bool (*orig_GetKeyHold)(int keyCode);
Vector3 (*get_eulerAngles)(void* transform);
void (*SetSelectedMusic)(void* instance, monoString* value);
int (*Input_get_touchCount)();
Touch (*Input_GetTouch)(int index);
Vector2 (*Touch_get_position)(void* touch);
int (*Touch_get_phase)(void* touch);
void (*set_time)(void *instance, float value);
void (*ToggleShadow)(void* instance);
// ─── Render Mode function pointers ───
void (*CaptureScreenshot)(monoString* filename);
int  (*Screen_get_width)();
int  (*Screen_get_height)();
void* (*get_bones)(void* renderer);
void* (*get_name)(void* obj);
void (*DoCatchup)(void *instance, float value);
void* (*get_defaultMaterial)(void* instance);
void (*DoCatchupDecayTween)(void* instance);
void (*UpdateSelection)(void* instance, int value);
void (*set_Age)(void* instance, int value);
void (*HandleAgeConfirmed)(void* instance);
void (*OkButtonPressed)(void* instance);
void (*AcceptConsent)(void* instance);
void (*OnStartRig)(void* instance);
void (*OnResetRig)(void* instance);
float PlayerFinalTargetSpeed;
float PlayerGravity;
float PlayerJumpHeight;
float PlayerAirJumpHeight;
float PlayerColliderHeight;
float PlayerJumpDiveVelocityY;
bool SelfElimation = false;
bool NoBoundaryLimit = false;
bool FreezePlayer = false;
float PlayerCoyoteTime;
bool DisableBoundaryImpact = false;
void* CharacterStumble = nullptr;
float isLocalPlayerSizeX=1,isLocalPlayerSizeY=1,isLocalPlayerSizeZ=1;
float isLocalPoliceSizeX=1,isLocalPoliceSizeY=1,isLocalPoliceSizeZ=1;
float isLocalTrainSizeX=1,isLocalTrainSizeY=1,isLocalTrainSizeZ=1;
float isLocalPickupSizeX,isLocalPickupSizeY,isLocalPickupSizeZ;
float RPlayerX;
float RPlayerY;
float RPlayerZ;
bool TeleportToPositionOnNewRun;
float PlayerPosXInput;
float PlayerPosYInput;
float PlayerPosZInput;
bool PlayerRotation = false;
bool TeleportToPostionQuick = false;
void* PlayerGlobalInstance = nullptr;
static float previousAnimationSpeed = 1.0f;
float AnimationSpeedValue = 1;
void *EventInstance;
bool EnableKeyboardSupport;
static City SelectedCity = CITY_TOKYO;
bool mapLoadedOnce = false;
bool prepareRouteNextMap = false;
bool IsChangeCity;
void* ThemeSystemInstance = nullptr;
int SetSeedsInput;
int lastSeedsValue;
int CurrentSeed = 0;
bool SeedLockedThisRun = false;
bool KillPending = false;
void* KillPendingInstance = nullptr;
bool CityChangePending = false;
bool RandomCityOnDeath = false;
bool FreezeAnimations = false;
bool NoAnimations = false;
bool AutoJump = false;
bool AutoDive = false;
bool AutoLeft = false;
bool AutoRight = false;
bool SmartAutoDodge = false;
struct RaycastHit {
    Vector3 m_Point;
    Vector3 m_Normal;
    uint32_t m_FaceID;
    float m_Distance;
    Vector2 m_UV;
    int m_Collider;
    char padding[256];
};
bool (*Physics_Raycast_Hit)(Vector3 origin, Vector3 direction, RaycastHit* hitInfo, float maxDistance);
void* (*RaycastHit_get_collider)(RaycastHit* hit);
void* (*Component_get_gameObject)(void* component);
monoString* (*Object_get_name)(void* obj);
bool NoLaneChangeDelay = false;
float DestinationBonus;
bool Teleport500m;
bool TeleportBoundaryLeft;
bool TeleportBoundaryRight;
bool TeleportBetweenLeft;
bool TeleportBetweenRight;
bool GodModeV1 = false;
bool GodModeV2 = false;
bool GodModeV3 = false;
bool GodModeV4 = false;
bool GodModeV5 = false;
bool UnlimitedEverything;
int SetCurrencySelectedType;
int SetCurrencyValue;
bool IsSetCurrencyValue = false;
bool UnlockAllCharactersAndSkins = false;
bool FreeShopping = false;
bool UnlockAllAchievements = false;
bool PurchasedShop = false;
bool BreakTheTopRun = false;
bool Always0Coins = false;
bool DoubleCoins = false;
int EndRunCoins;
bool InstantLetterPickupButton = false;
bool FreeAllProducts = false;
int setfpsvalue;
bool (*orig_GetKey)(int keyCode);
bool IsIncreaseCost = false;
bool IsOnRevivedWithCurrency = false;
void* ReviveTimeData = nullptr;
bool InstantLeave = false;
bool UnlimitedReviveTime = false;
bool FastReset = false;
bool PendingRestart = false;
bool PendingUIQuick = false;
bool CoinSpeedupChallenge;
bool CoinInstantLeave;
int TotalCoins = 0;
int PreviousTotalCoins = 0;
bool PendingKill = false;
bool IsReviveWithKeys = false;
int SetReviveCostInput = 0;
bool IsGetReviveCost = false;
float ReviveTime;
bool IsNoDelayDismiss = false;
bool IsPauseButtonClicked = false;
bool IsGetCountdownTime = false;
int CountdownTime = 3;
monoString *PlayerNameInput;
monoString *UsernameInput;
monoString *HoverboardNameInput;
monoString *HoverboardPowerNameInput;
monoString *CityNameInput;
monoString *MissionDescriptionInput;
monoString *AchievementHeaderInput;
monoString *AchievementDescriptionInput;
monoString *WordHuntInput;
monoString *CountryNameInput;
bool IsChangePlayerName;
bool IsChangeUsername;
bool IsChangeHoverboardName;
bool IsChangeHoverboardPowerName;
bool IsChangeCityName;
bool IsChangeMissionDescription;
bool IsChangeAchievementHeader;
bool IsChangeAchievementDescription;
bool IsChangeWordHunt;
bool IsChangeCountryName;
bool ResponsiveGUI;
void* SliceManager = nullptr;
bool HideGUISwitch;
bool IsPrepareBackgroundForView = false;
bool IsShow = false;
bool IsOnPopulateMesh = false;
bool Isset_Visible = false;
bool IsHandleOnChangeTrack = false;
bool IsHandleOnStumble = false;
bool IsOnCoinPickedUp = false;
bool IsOnNonCoinPickupPickedUp = false;
bool IsOnHeadstartEngagedOrIncreased = false;
bool IsOnScoreBoosterAdded = false;
bool IsPlayAudio = false;
bool IsSetMusicFilters = false;
bool IsFastMysteryBoxOpen = false;
bool IsIsActiveSetCompletedAndClaimed = false;
bool IsIsValidWithAds = false;
int MissionSetInput;
bool IsPlayerActive = false;
const char *Name;
bool CameraSpinbotX;
bool CameraSpinbotY;
bool CameraSpinbotZ;
int CameraSpinbotSpeed = 1;
void *myCam = nullptr;
void* CamInst = nullptr;
bool CameraRotation;
float RCamX;
float RCamY;
float RCamZ;
bool EnableCamPos;
bool TwoDMode;
bool TwoDModeReverse;
float CameraPosXSlider;
float CameraPosYSlider;
float CameraPosZSlider;
bool firstPerson;
bool IsDeferredShading;
bool CurvedCamera;
float CurveX;
float CurveY;
float AutoBendStrength = 0.0000;
bool AutoBendSwitch = false;
float AutoBendSpeed = 0.0f;
float AutoBendStrafeTime = 0.0f; 
float BHopStrength = 1;
bool BHopStrafing;
float BHopSpeed = 0.05f;
float CameraSpinDurationSlider = 1.0f;
float BHopStrafeTime = 0.0f;
bool orthographic;
float orthographicsize;
static float prevNearClip = 0.5f;
static float prevFarClip = 1100.0f;
float nearClip;
float farClip;
float AspectSlider;
static bool aspectInitialized = false;
static float previousAspectSlider = 0.0f;
static float defaultAspect = 0.0f;
float currentAspect;
bool ResetAspectClicked = false;
bool EnableFog;
float FogE = 680.0f;
float FogS = 450.0f;
Color SetColorFog = Color::classic();
bool RainbowFog;
std::chrono::steady_clock::time_point lastColorChangeTime = std::chrono::steady_clock::now();
int colorIndex = 0;
float cycleRed = 255.0f;
float cycleGreen = 0.0f;
float cycleBlue = 0.0f;
bool increasingRed = false;
bool increasingGreen = true;
bool increasingBlue = false;
float rainbowSpeed = 5.0f;
Color SkyColor = Color::red();
Color ColorGui = Color::white();
bool SkyBoxColor = false;
bool IsPlaySpeedStripes = false;
bool IsStopSpeedStripes = false;
bool IsOnReset = false;
bool IsApplyFollow = false;
bool IsApplyStop = false;
float CameraShakeDurationSlider;
float CameraShakePowerSlider;
float CameraTiltSlider;
bool IsOnCharacterImpact = false;
bool SpawnReviveEffect = false;
bool TogglePlaySpeedStripes = false;
bool ToggleStopSpeedStripes = false;
bool NoCharacterTexture = false;
bool InvisiblePlayer = false;
bool prev_NoCharacterTexture = false;
bool prev_InvisiblePlayer = false;
bool IsNoShadow = false;
void* CharacterEffectsController = nullptr;
bool IsShowGrind = false;
bool IsShowFlightPuffEffect = false;
bool IsShowPogostickEffects = false;
bool IsShowScoreBoosterEffects = false;
bool IsShowReviveEffect = false;
bool IsShowSprayCan = false;
bool IsOnEnablePickupAnimation = false;
bool IsShowDizzyStars = false;
bool IsShowHoverboardCrashEffect = false;
bool IsShowRollDirt = false;
bool IsShowBushLeaves = false;
bool RainbowSky;
std::chrono::steady_clock::time_point lastSkyColorChangeTime = std::chrono::steady_clock::now();
float skyRed = 255.0f;
float skyGreen = 0.0f;
float skyBlue = 0.0f;
bool increasingSkyRed = false;
bool increasingSkyGreen = true;
bool increasingSkyBlue = false;
float skyRainbowSpeed = 5.0f;
bool RainbowDust;
std::chrono::steady_clock::time_point lastDustColorChangeTime = std::chrono::steady_clock::now();
std::chrono::steady_clock::time_point lastGUIColorChangeTime = std::chrono::steady_clock::now();
float dustRed = 255.0f;
float dustGreen = 0.0f;
float dustBlue = 0.0f;
bool increasingDustRed = false;
bool increasingDustGreen = true;
bool increasingDustBlue = false;
Color SetColorDust = Color::defaultDust();
float dustRainbowSpeed = 5.0f;
float guiRainbowSpeed = 5.0f;
bool ChangeRockColor;
bool ChangeDustColor;
bool ChangeLeavesColor;
float RollDustSize = 5.0f;
float RollRockSize = 0.6000000238418579f;
float LeavesSize = 0.800000011920929f;
static float prevRollDustSize = 5.0f;
static float prevLeavesSize = 0.800000011920929f;
static float prevRollRockSize = 0.6000000238418579f;
bool IsHideDizzyStars = false;
bool IsHideBushLeaves = false;
bool IsHideRollDirt = false;
bool IsHideGrind = false;
bool IsHideAll = false;
float BackgroundDistanceSlider;
float fovvalue = 1;
bool isSpinbotX = false;
bool isSpinbotY = false;
bool isSpinbotZ = false;
bool isSpinbotCrazy = false;
bool IsSpinbotPoliceX;
bool IsSpinbotPoliceY;
bool IsSpinbotPoliceZ;
bool IsSpinbotPoliceCrazy;
bool IsSpinbotTrainX;
bool IsSpinbotTrainY;
bool IsSpinbotTrainZ;
bool IsSpinbotTrainCrazy;
float isSpinbotSpeedValueX = 1.0f;
float isSpinbotSpeedValueY = 1.0f;
float isSpinbotSpeedValueZ = 1.0f;
float isPoliceSpinbotSpeedValueX = 1.0f;
float isPoliceSpinbotSpeedValueY = 1.0f;
float isPoliceSpinbotSpeedValueZ = 1.0f;
float isLocalPoliceRotationX;
float isLocalPoliceRotationY;
float isLocalPoliceRotationZ;
bool PoliceRotation = false;
float RPoliceX;
float RPoliceY;
float RPoliceZ;
float AnimationSpeedValuePolice = 1;
float AnimationSpeedValueDog = 1;
float previousAnimationSpeedPolice = 1;
float previousAnimationSpeedDog = 1;
bool LaneChangeSpinbot = false;
float timescalevalue = 0;
float timescaleaudio = 1;
bool TieTimeScale = false;
void* MusicSource = nullptr;
void* CharacterAudioSource1 = nullptr;
void* CharacterAudioSource2 = nullptr;
void* CharacterAudioSource3 = nullptr;
bool FrameAdvance;
bool isAdvance;
int ForwardFramesSlider = 1;
bool IsNoclipEnabled;
bool IsPickUpHitPickups = false;
bool IsPickUp = false;
bool IsPickUpPogostick = false;
bool IsOnPickedUp = false;
float recordedTimescale = 1.0f;
float ElapsedRunTime;
bool MacrobotRecordingMode = false;
bool MacrobotPlaybackMode = false;
bool ChallengeOne = false;
bool ChaosMirrorControls = false;
bool ChaosAutoSwipe = false;
bool ToggleStartEndPosition = false;
bool ToggleStartEnd_ForceDisable = false;
bool ShowPlayerPosition = false;
bool ShowCheatIndicator = false;
bool ShowEndLevelInfo = false;
bool InfiniteJumps = false;
bool IsStumble = false;
bool IsApplyGravity = false;
bool ClipIntoTrains = false;
bool InstantLaneChange = false;
bool ShowLevelPercentage = false;
float LevelEndPosition;
Vector3 StartEndInitialPosition = Vector3::Zero();
bool HasStartEndInitialized = false;
bool HasStartEndTriggered = false;
float RealUnscaledTime = 0.0f;
std::chrono::steady_clock::time_point SlowdownStartTime;
const float TransitionDuration = 8.0f;
float SlowdownTotalDuration = 8.0f;
bool IsReturningToNormalSpeed = false;
std::chrono::steady_clock::time_point SpeedReturnStartTime;
float (*get_ElapsedRunTime)(void *instance);
int JumpCount = 0;
int DiveCount = 0;
int LaneLeftCount = 0;
int LaneRightCount = 0;
const float SlowdownDuration = 2.0f;
const float HoldDuration = 8.0f;
const float ReturnDuration = 2.0f;
const float MinTimeScale = 0.05f;
const float MaxTimeScale = 1.0f;
bool startedNewRun = false;
float TimeScaleAtRecordingStart = 1.0f;
float MacrobotRecordedTimeScale = 1.0f;
float ToggleStartEnd_OriginalTimescale = 1.0f;
bool ToggleStartEnd_HasSavedTimescale = false;
float LastKnownTimeScale = 1.0f;
static double PlaybackClock = 0.0;
static double PlaybackAccumulator = 0.0;
static constexpr double PlaybackStep = 1.0 / 240.0;
bool ShowCurrentSeeds;
bool DisplaySwipeCounter;
bool DisplayRunTime;
bool DisplaySystemTime;
bool DisplaySwipePerSecond;
bool Combine;
bool ShowMacrobotInfo;
bool TextBold;
bool TextOutline;
bool TextRainbow;
int TextSize = 25;
Color SetColorText = Color::White();
int SeedsDisplay;
static int lastSetSeedsInput = 0;
int ShowSwipeCounter = 0;
int PreviousSwipeCounter = 0;
int SwipePerSecond = 0;
int decayRate = 1;
bool UnlimitedPowerup = false;
bool NoHoverboardCooldown = false;
bool Isget_ShouldHideIndicator = false;
bool Isget_WithinHeadstartTimer = false;
bool Isget_WithinBoosterTimer = false;
bool Isget_CanUseBooster = false;
bool IsShowHoverboard = false;
bool IsShowHoverboardV2 = false;
bool IsTryToActivateHoverboard = false;
bool IsShowSneakers = false;
bool IsShowSneakersV2 = false;
bool IsFinishFlight = false;
bool IsShowFlight = false;
bool IsShowPogostick = false;
bool IsShowMagnet = false;
bool IsSetFlightState = false;
bool IsSetPogostickState = false;
bool IsSetMagnetState = false;
bool IsStartMagnetizer = false;
float JetpackTargetHeight;
float JetpackHeightAdjustmentTime;
float JetpackCoinZStartPosition;
float JetpackCoinYPosition;
float JetpackDistanceBetweenCoins;
int JetpackCoinsBetweenPathNodes;
float PogoStickJumpHeightSlider;
float PogoStickJumpDistanceSlider;
float PogoStickJumpApexTime;
int PogoStickCoinsRows;
float PogoStickZStart;
float PogoStickZEnd;
float PogoStickYOffset;
int PowerType;
int GoldenStartType;
int CoolDown;
bool SpawnPowerUp;
bool CoinsRush;
bool GoldenStart;
bool IsOnTeleportEffectActivated = false;
bool IsOnGliderEffectActivated = false;
bool IsOnLowriderEffectActivated = false;
bool IsOnSpeedupEffectActivated = false;
bool IsAnimateButtonGlow = false;
bool IsHandleMagnetPickedUp = false;
bool IsHandleJetpackPickedUp = false;
bool IsHandleSuperSneakersPickedUp = false;
bool IsHandleDoubleScorePickedUp = false;
bool IsHandleMysteryPowerupPickedUp = false;
bool IsHandlePogostickPickedUp = false;
bool IsSpawnLoadedHoverboard = false;
bool IsSneakersAnimations = false;
bool IsSpawnCoin = false;
bool Magnet, Jetpack, Sneakers, DoubleScore;
bool Hoverboard, Pogostick, MysteryPowerup;
bool IsUpdate_GuardAndDogBehaviour = false;
bool IsHandleOnCharacterStumbleRecovered = false;
bool ChasePoliceman;
bool PlayAsPoliceman;
bool ZeroReactionDelay;
bool IsJump = false;
bool IsDive = false;
bool IsChangeLane = false;
bool SpeedMania;
bool Underground = false;
bool IsRemoveAllPowerupsAndCoins = false;
bool NoPickupDespawn = false;
bool NoPickupRotation = false;
float PickupRotationSpeed;
float PickupRotationOffset;
bool InvisibleTrack = false;
bool RemoveCityModels = false;
bool DestroyTheMap = false;
int PowerupLevelSlider;
float CoinLengthSlider;
bool AllowTrainRotation = false;
bool StopMovingTrain = false;
float RTrainX, RTrainY, RTrainZ;
float SpinbotTrainX = 1.0f, SpinbotTrainY = 1.0f, SpinbotTrainZ = 1.0f;
float TrainSpeedSlider = 0;
uint64_t CityChangeStartTime = 0;
bool BypassKillHook = false;
const uint64_t CITY_CHANGE_TIMEOUT_MS = 5000;
void* EndRunSlice = nullptr;
bool Freecam = false;
Vector3 FreecamPos;
float FreecamYaw = 0.0f;
float FreecamPitch = 0.0f;
float FreecamSpeed = 0.6f;
float FreecamRotSpeed = 1.5f;
bool FreecamInitialized = false;
DeathCause KillPendingCause;
void* ChangeMusicInstance = nullptr;
bool ChangeMusicInitialized = false;
void* SettingsModel = nullptr;
Vector2 LastTouchPos;
bool TouchRotating = false;
float TouchSensitivity = 0.15f; 
bool ChangeAudioSpeed = false;
bool LegacyMusicMechanic = false;
volatile float g_JoystickX = 0.0f;
volatile float g_JoystickY = 0.0f;
float g_SmoothJoyX = 0.0f;
float g_SmoothJoyY = 0.0f;
void* _menuCharacter = nullptr;
void* _menucharacterGraphics = nullptr;
std::unordered_map<void*, Vector3> originalScaleCache;
std::unordered_map<void*, Vector3> defaultScales;
void* cachedBones[26] = { nullptr };
void* _modelGraphics = nullptr;
void* headRenderer = nullptr;
void* Bone_R_Thumb_jnt;
void* Bone_R_Index_jnt;
void* Bone_L_Clavicle_jnt;
void* Bone_L_Shoulder_jnt;
void* Bone_L_Elbow_jnt;
void* Bone_L_Hand_jnt;
void* Bone_L_HandTip_jnt;
void* Bone_L_Thumb_jnt;
void* Bone_L_Index_jnt;
void* Bone_R_Clavicle_jnt;
void* Bone_R_Foot_jnt;
void* Bone_R_Toes_jnt;
void* Bone_R_Elbow_jnt;
void* Bone_R_Leg_jnt;
void* Bone_R_Shoulder_jnt;
void* Bone_LowerSpine_jnt;
void* Bone_Head_jnt;
void* Bone_Root_jnt;
void* Bone_R_Knee_jnt;
void* Bone_head_misc_jnt;
void* Bone_L_Knee_jnt;
void* Bone_L_Leg_jnt;
void* Bone_L_Toes_jnt;
void* Bone_R_Hand_jnt;
void* Bone_L_Foot_jnt;
void* Bone_R_HandTip_jnt;
int melValue = 0;
bool ChangeGUIColor = false;
bool RainbowGUIColor = false;
static bool goldenActivated = false;
void* SoildColorMaterial = nullptr;
std::unordered_map<void*, bool> loggedRenderers;
void* AgeSelectionInstance = nullptr;
void* AgeGateHandler = nullptr;
void* DataHandlingHandler = nullptr;
void* DataConsentHandler = nullptr;
static bool ageBypassDone = false;
bool IsAgeSet = false;
bool AgeConfirmed = false;
bool DataHandlingContinued = false;
Anchor SwipeAnchor        = Anchor::TOP_LEFT;
Anchor SeedAnchor         = Anchor::TOP_LEFT;
Anchor SpeedrunTimeAnchor        = Anchor::TOP_LEFT;
Anchor TimeAnchor   = Anchor::TOP_LEFT;
Anchor MacrobotAnchor     = Anchor::TOP_LEFT;
Anchor PlayerPosAnchor    = Anchor::TOP_LEFT;
Anchor CheatIndicatorAnchor = Anchor::TOP_LEFT;
Anchor FpsAnchor          = Anchor::TOP_LEFT;
bool ShowFPS = false;
static float currentFPS = 0.0f;
static float fpsTimeAccumulator = 0.0f;
static int fpsFrames = 0;
int TextOpacity = 128;
float TextRainbowSpeed = 1.0f;
void *PauseSlice = NULL;
void *RunStateCountdown = NULL;
void *CameraRigController = NULL;
float GameCountdownTime;
bool pendingRigReset = false;

bool hook_GetKey(int keyCode) {
    return orig_GetKey(keyCode);
}
bool hook_GetKeyHold(int keyCode) {
    return orig_GetKeyHold(keyCode);
}
bool IsKeyDown(int key) {
    return hook_GetKeyHold(key);
}

extern "C"
JNIEXPORT void JNICALL
Java_meina_ai_modmenu_FloatingModMenuService_nativeJoystick(JNIEnv*, jclass, jfloat x, jfloat y)
{
    g_JoystickX = x;
    g_JoystickY = y;
}

extern "C"
JNIEXPORT jfloat JNICALL
Java_meina_ai_modmenu_FloatingModMenuService_getTimescaleValue(JNIEnv *env, jclass type) {
    return (timescalevalue != 0.0f) ? timescalevalue : 1.0f;
}
uint64_t GetTimeMs() {
    struct timespec ts;
    clock_gettime(CLOCK_MONOTONIC, &ts);
    return (uint64_t)(ts.tv_sec * 1000ULL + ts.tv_nsec / 1000000ULL);
}
using Clock = std::chrono::steady_clock;
std::deque<std::pair<Clock::time_point, int>> swipeEvents;
Clock::time_point lastUpdateTime = Clock::now();
std::string GetSystemTime() {
    std::time_t now = std::time(0);
    std::tm* localTime = std::localtime(&now);
    char buffer[9];
    std::strftime(buffer, sizeof(buffer), "%H:%M:%S", localTime);
    return std::string(buffer);
}
void DrawESP(PoisonModzEsp esp, int screenWidth, int screenHeight) {
    char buf[128];
    if (ShowFPS) {
        snprintf(buf, sizeof(buf), "FPS: %.0f", currentFPS);
        esp.DrawText(SetColorText, buf,
                     FpsAnchor, TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
    }
    if (DisplaySwipeCounter && DisplaySwipePerSecond && Combine) {
        snprintf(buf, sizeof(buf), "%d | %d", SwipePerSecond, ShowSwipeCounter);
        esp.DrawText(SetColorText, buf,
                     SwipeAnchor, TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
    } else {
        if (DisplaySwipePerSecond) {
            snprintf(buf, sizeof(buf), "Swipe Per Second: %d", SwipePerSecond);
            esp.DrawText(SetColorText, buf,
                         SwipeAnchor, TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
        }
        if (DisplaySwipeCounter) {
            snprintf(buf, sizeof(buf), "Swipe Counter: %d", ShowSwipeCounter);
            esp.DrawText(SetColorText, buf,
                         SwipeAnchor, TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
        }
    }
    if (ShowCurrentSeeds) {
        snprintf(buf, sizeof(buf), "Seed: %d", SeedsDisplay);
        esp.DrawText(SetColorText, buf,
                     SeedAnchor, TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
    }
    if (DisplayRunTime) {
        int totalMilliseconds = static_cast<int>(ElapsedRunTime * 1000);
        int hours        = totalMilliseconds / 3600000;
        int minutes      = (totalMilliseconds % 3600000) / 60000;
        int seconds      = (totalMilliseconds % 60000) / 1000;
        int milliseconds = totalMilliseconds % 1000;
        if (hours > 0)
            snprintf(buf, sizeof(buf), "Timer: %d:%02d:%02d.%03d", hours, minutes, seconds, milliseconds);
        else if (minutes > 0)
            snprintf(buf, sizeof(buf), "Timer: %d:%02d.%03d", minutes, seconds, milliseconds);
        else
            snprintf(buf, sizeof(buf), "Timer: %d.%03d", seconds, milliseconds);
        esp.DrawText(SetColorText, buf,
                     SpeedrunTimeAnchor, TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
    }
    if (DisplaySystemTime) {
        snprintf(buf, sizeof(buf), "System Time: %s", GetSystemTime().c_str());
        esp.DrawText(SetColorText, buf,
                     TimeAnchor, TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
    }
    if (ShowMacrobotInfo) {
        const char* modeText = MacrobotRenderMode ? "Rendering" :
            (MacrobotRecordingMode ? "Recording" :
            (MacrobotPlaybackMode ? "Playback" : "Idle"));
        snprintf(buf, sizeof(buf), "Macrobot: %s", modeText);
        esp.DrawText(SetColorText, buf,
                     MacrobotAnchor, TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
        snprintf(buf, sizeof(buf), "Frame: %u / %u", MacroBotFrameCounter,
                 MacrobotPlaybackMode ? MacroBotTotalFrames : MacroBotFrameCounter);
        esp.DrawText(SetColorText, buf,
                     MacrobotAnchor, TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
        snprintf(buf, sizeof(buf), "Inputs: %d | Seed: %d", (int)MacroBotInputs.size(), MacroBotRecordedSeed);
        esp.DrawText(SetColorText, buf,
                     MacrobotAnchor, TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
        if (MacrobotPlaybackMode) {
            snprintf(buf, sizeof(buf), "Drift: %.2f", MacroBotDriftAmount);
            esp.DrawText(SetColorText, buf,
                         MacrobotAnchor, TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
        }
        if (MacrobotRenderMode) {
            snprintf(buf, sizeof(buf), "Render: %u / %u", MacroBotRenderFrameIndex, MacroBotTotalFrames);
            esp.DrawText(SetColorText, buf,
                         MacrobotAnchor, TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
        }
        if (MacroBotRenderComplete) {
            esp.DrawText(SetColorText, "Render complete! Assembling video...",
                         MacrobotAnchor, TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
        }
    }
    if (ShowPlayerPosition && PlayerGlobalInstance) {
        void* playerTr = get_transform(PlayerGlobalInstance);
        Vector3 pos = get_position(playerTr);
        Quaternion rot = get_rotation(playerTr);
        snprintf(buf, sizeof(buf),
                 "Player Debug:\nPos: X: %.2f | Y: %.2f | Z: %.2f\nRot: X: %.2f | Y: %.2f | Z: %.2f | W: %.2f",
                 pos.X, pos.Y, pos.Z, rot.X, rot.Y, rot.Z, rot.W);
        esp.DrawText(SetColorText, buf,
                     PlayerPosAnchor,
                     TextSize, TextOutline, TextRainbow, TextOpacity, TextRainbowSpeed);
    }
    if (ShowCheatIndicator) {
        bool isCheat = false;
        if (GodModeV1 || GodModeV2 || GodModeV3 || GodModeV4 || GodModeV5) isCheat = true;
        if (IsNoclipEnabled || NoBoundaryLimit || DisableBoundaryImpact || ClipIntoTrains || InvisibleTrack || RemoveCityModels || DestroyTheMap || Underground) isCheat = true;
        if (InvisiblePlayer || NoCharacterTexture || FreezePlayer || FreezeAnimations || NoAnimations) isCheat = true;
        if (AutoJump || AutoDive || AutoLeft || AutoRight || NoLaneChangeDelay || InstantLaneChange) isCheat = true;
        if (SpeedMania || InfiniteJumps || IsStumble || IsApplyGravity) isCheat = true;
        if (timescalevalue != 0.0f && timescalevalue != 1.0f) isCheat = true;
        if (AllowTrainRotation || StopMovingTrain || isSpinbotX || isSpinbotY || isSpinbotZ || isSpinbotCrazy || LaneChangeSpinbot) isCheat = true;
        if (Freecam || AutoBendSwitch || CameraSpinbotX || CameraSpinbotZ || CameraSpinbotY || firstPerson || orthographic) isCheat = true;
        if (TeleportToPostionQuick) isCheat = true;
        
        Color indColor = isCheat ? Color::Red() : Color::Green();
        esp.DrawText(indColor, "\xE2\xAC\xA4", CheatIndicatorAnchor, TextSize * 1.1f, TextOutline, false, TextOpacity, 0);
    }
}
bool SyncAudioWithTimescale = false;
extern "C"
JNIEXPORT void JNICALL
Java_meina_ai_modmenu_FloatingModMenuService_DrawOn(JNIEnv *env, jclass type, jobject espView, jobject canvas) {
                es = PoisonModzEsp(env, espView, canvas);
    if (es.isValid()){
        DrawESP(es, es.getWidth(), es.getHeight());
    }
}
float (*orig_get_deltaTime)();
float hook_get_deltaTime() {
    float result = orig_get_deltaTime();
    if (MacrobotRecordingMode || MacrobotPlaybackMode) {
        return MacroBotFixedDt;
    }
    return result;
}
inline void RainbowCycleStep(float& r, float& g, float& b,
                             bool& incR, bool& incG, bool& incB,
                             float speed,
                             std::chrono::steady_clock::time_point& lastTime,
                             Color& outColor, float alpha = 1.0f) {
    auto now = std::chrono::steady_clock::now();
    if (std::chrono::duration<float>(now - lastTime).count() < (0.1f / speed)) return;
    if (incG) {
        g += speed;
        if (g >= 255.0f) { g = 255.0f; incG = false; incB = true; }
    } else if (incB) {
        b += speed;
        if (b >= 255.0f) { b = 255.0f; incB = false; incR = true; }
    } else if (incR) {
        r += speed;
        if (r >= 255.0f) { r = 255.0f; incR = false; incG = true; }
    }
    if (!incG) { g -= speed; if (g <= 0.0f) g = 0.0f; }
    if (!incB) { b -= speed; if (b <= 0.0f) b = 0.0f; }
    if (!incR) { r -= speed; if (r <= 0.0f) r = 0.0f; }
    outColor = Color(r / 255.0f, g / 255.0f, b / 255.0f, alpha);
    lastTime = now;
}
void UpdateDustRainbowColor() {
    if (!RainbowDust) return;
    RainbowCycleStep(dustRed, dustGreen, dustBlue,
                     increasingDustRed, increasingDustGreen, increasingDustBlue,
                     dustRainbowSpeed, lastDustColorChangeTime, SetColorDust);
}
void UpdateSkyRainbowColor() {
    if (!RainbowSky) return;
    RainbowCycleStep(skyRed, skyGreen, skyBlue,
                     increasingSkyRed, increasingSkyGreen, increasingSkyBlue,
                     skyRainbowSpeed, lastSkyColorChangeTime, SkyColor);
}
void UpdateRainbowColor() {
    if (!RainbowFog) return;
    RainbowCycleStep(cycleRed, cycleGreen, cycleBlue,
                     increasingRed, increasingGreen, increasingBlue,
                     rainbowSpeed, lastColorChangeTime, SetColorFog);
}
void UpdateGuiRainbowColor() {
    if (!RainbowGUIColor) return;
    RainbowCycleStep(dustRed, dustGreen, dustBlue,
                     increasingDustRed, increasingDustGreen, increasingDustBlue,
                     guiRainbowSpeed, lastGUIColorChangeTime, ColorGui);
}
void AutoBend() {
    AutoBendStrafeTime += AutoBendSpeed; 
    CurveX = AutoBendStrength * sinf(AutoBendStrafeTime); 
}
void BHopStrafe() {
    static float BHopStrafeTime = 0.0f; 
    static bool isSpinning = false;
    static float spinTimer = 0.0f;
    
    BHopStrafeTime += BHopSpeed;
    float baseRCamY = BHopStrength * sinf(BHopStrafeTime);

    if (firstPerson && !isSpinning && hook_GetKey(102)) { // KeyCode.F
        isSpinning = true;
        spinTimer = 0.0f;
    }

    if (isSpinning && firstPerson) {
        float effectiveTimescale = (timescalevalue != 0.0f) ? timescalevalue : 1.0f;
        float dt = orig_get_deltaTime() * effectiveTimescale;
        spinTimer += dt;
        
        float duration = (CameraSpinDurationSlider > 0.0f) ? CameraSpinDurationSlider : 1.0f;
        if (spinTimer >= duration) {
            spinTimer = duration;
            isSpinning = false;
        }
        
        // Ease-in and ease-out using cosine curve for a perfectly smooth 360 spin
        float progress = spinTimer / duration;
        float spinAngle = 360.0f * (0.5f - 0.5f * cosf(progress * 3.1415926535f)); 
        RCamY = baseRCamY + spinAngle;
    } else {
        isSpinning = false;
        RCamY = baseRCamY;
    }
}
void UpdateFreecam(void* camTransform)
{
    if (!camTransform) return;
    if (!FreecamInitialized)
    {
        FreecamPos = get_position(get_transform(camTransform));
        Vector3 rot = get_eulerAngles(camTransform);
        FreecamYaw   = rot.Y;
        FreecamPitch = rot.X;
        FreecamInitialized = true;
    }
    if (Input_get_touchCount && Input_GetTouch)
    {
        int touchCount = Input_get_touchCount();
        if (touchCount == 1)
        {
            Touch touch = Input_GetTouch(0);
            Vector2 pos = touch.m_Position;
            int phase   = touch.m_Phase;
            if (phase == TouchPhase_Began)
            {
                LastTouchPos = pos;
                TouchRotating = true;
            }
            if (phase == TouchPhase_Moved && TouchRotating)
            {
                Vector2 delta;
                delta.X = pos.X - LastTouchPos.X;
                delta.Y = pos.Y - LastTouchPos.Y;
                FreecamYaw   += delta.X * TouchSensitivity;
                FreecamPitch -= delta.Y * TouchSensitivity;
                LastTouchPos = pos;
            }
            if (phase == TouchPhase_Ended || phase == TouchPhase_Canceled)
            {
                TouchRotating = false;
            }
        }
    }
    if (IsKeyDown(KeyCode_LeftArrow))  FreecamYaw  -= FreecamRotSpeed;
    if (IsKeyDown(KeyCode_RightArrow)) FreecamYaw  += FreecamRotSpeed;
    if (IsKeyDown(KeyCode_UpArrow))    FreecamPitch -= FreecamRotSpeed;
    if (IsKeyDown(KeyCode_DownArrow))  FreecamPitch += FreecamRotSpeed;
    if (FreecamPitch > 89.0f)  FreecamPitch = 89.0f;
    if (FreecamPitch < -89.0f) FreecamPitch = -89.0f;
    Quaternion rot = EulerAngles(FreecamPitch, FreecamYaw, 0.0f);
    Vector3 forward = Quaternion_Forward(rot);
    Vector3 right   = Quaternion_Right(rot);
    Vector3 up      = Vector3(0.0f, 1.0f, 0.0f);
    float speed = FreecamSpeed;
    if (IsKeyDown(KeyCode_LeftShift))
        speed *= 2.5f;
    if (IsKeyDown(KeyCode_w)) FreecamPos = FreecamPos + forward * speed;
    if (IsKeyDown(KeyCode_s)) FreecamPos = FreecamPos - forward * speed;
    if (IsKeyDown(KeyCode_d)) FreecamPos = FreecamPos + right   * speed;
    if (IsKeyDown(KeyCode_a)) FreecamPos = FreecamPos - right   * speed;
    if (IsKeyDown(KeyCode_e)) FreecamPos = FreecamPos + up * speed;
    if (IsKeyDown(KeyCode_q)) FreecamPos = FreecamPos - up * speed;
    const float deadzone = 0.05f;
    const float smoothFactor = 12.0f; 
    float dt = get_deltaTime(PlayerGlobalInstance);
    g_SmoothJoyX += (g_JoystickX - g_SmoothJoyX) * smoothFactor * dt;
    g_SmoothJoyY += (g_JoystickY - g_SmoothJoyY) * smoothFactor * dt;
    float joyX = (fabs(g_SmoothJoyX) > deadzone) ? g_SmoothJoyX : 0.0f;
    float joyY = (fabs(g_SmoothJoyY) > deadzone) ? g_SmoothJoyY : 0.0f;
    float magnitude = sqrtf(joyX * joyX + joyY * joyY);
    if (magnitude > 1.0f)
    {
        joyX /= magnitude;
        joyY /= magnitude;
        magnitude = 1.0f;
    }
    if (magnitude > 0.0f)
    {
        FreecamPos = FreecamPos + right   * (joyX * speed * magnitude);
        FreecamPos = FreecamPos + forward * (-joyY * speed * magnitude);
    }
    void* camTr = get_transform(camTransform);
    if (camTr)
    {
        set_localPosition(camTr, FreecamPos);
        set_rotation(camTr, rot);
    }
}
void RecordMacroBotInput(uint8_t action) {
    if (!MacrobotRecordingMode) return;
    if (action < 5) MacroBotPendingInput[action] = true;
}
void SaveMacroBotRecording() {
    mkdir("/sdcard/Download", 0777);
    mkdir("/sdcard/Download/Annette", 0777);
    mkdir("/sdcard/Download/Annette/macros", 0777);
    char filename[256];
    snprintf(filename, sizeof(filename), "/sdcard/Download/Annette/macros/macro_seed%d.bin", MacroBotRecordedSeed);
    std::ofstream file(filename, std::ios::binary);
    if (!file.is_open()) return;
    uint32_t magic = 0x4D424F54;
    uint32_t version = 1;
    int32_t seed = MacroBotRecordedSeed;
    uint32_t totalFrames = MacroBotFrameCounter;
    uint32_t inputCount = (uint32_t)MacroBotInputs.size();
    uint32_t snapshotCount = (uint32_t)MacroBotSnapshots.size();
    file.write((char*)&magic, 4);
    file.write((char*)&version, 4);
    file.write((char*)&seed, 4);
    file.write((char*)&totalFrames, 4);
    file.write((char*)&inputCount, 4);
    file.write((char*)&snapshotCount, 4);
    for (auto& inp : MacroBotInputs) {
        file.write((char*)&inp.frame, 4);
        file.write((char*)&inp.action, 1);
    }
    for (auto& snap : MacroBotSnapshots) {
        file.write((char*)&snap.frame, 4);
        file.write((char*)&snap.position.X, 4);
        file.write((char*)&snap.position.Y, 4);
        file.write((char*)&snap.position.Z, 4);
        file.write((char*)&snap.rotation.X, 4);
        file.write((char*)&snap.rotation.Y, 4);
        file.write((char*)&snap.rotation.Z, 4);
        file.write((char*)&snap.rotation.W, 4);
    }
    file.close();
}
bool LoadMacroBotRecording() {
    char filename[256];
    int loadSeed = (SetSeedsInput != 0) ? SetSeedsInput : MacroBotRecordedSeed;
    snprintf(filename, sizeof(filename), "/sdcard/Download/Annette/macros/macro_seed%d.bin", loadSeed);
    std::ifstream file(filename, std::ios::binary);
    if (!file.is_open()) return false;
    uint32_t magic, version;
    int32_t seed;
    uint32_t totalFrames, inputCount, snapshotCount;
    file.read((char*)&magic, 4);
    if (magic != 0x4D424F54) { file.close(); return false; }
    file.read((char*)&version, 4);
    file.read((char*)&seed, 4);
    file.read((char*)&totalFrames, 4);
    file.read((char*)&inputCount, 4);
    file.read((char*)&snapshotCount, 4);
    MacroBotRecordedSeed = seed;
    MacroBotTotalFrames = totalFrames;
    MacroBotInputs.clear();
    MacroBotSnapshots.clear();
    MacroBotInputs.resize(inputCount);
    MacroBotSnapshots.resize(snapshotCount);
    for (uint32_t i = 0; i < inputCount; i++) {
        file.read((char*)&MacroBotInputs[i].frame, 4);
        file.read((char*)&MacroBotInputs[i].action, 1);
    }
    for (uint32_t i = 0; i < snapshotCount; i++) {
        file.read((char*)&MacroBotSnapshots[i].frame, 4);
        file.read((char*)&MacroBotSnapshots[i].position.X, 4);
        file.read((char*)&MacroBotSnapshots[i].position.Y, 4);
        file.read((char*)&MacroBotSnapshots[i].position.Z, 4);
        file.read((char*)&MacroBotSnapshots[i].rotation.X, 4);
        file.read((char*)&MacroBotSnapshots[i].rotation.Y, 4);
        file.read((char*)&MacroBotSnapshots[i].rotation.Z, 4);
        file.read((char*)&MacroBotSnapshots[i].rotation.W, 4);
    }
    file.close();
    return true;
}
// ─── Render Mode helpers ───
void PrepareRenderDirectory() {
    mkdir("/sdcard/Download", 0777);
    mkdir("/sdcard/Download/Annette", 0777);
    mkdir("/sdcard/Download/Annette/renders", 0777);
    time_t now = time(nullptr);
    struct tm* t = localtime(&now);
    snprintf(MacroBotActiveRenderDir, sizeof(MacroBotActiveRenderDir),
        "/sdcard/Download/Annette/renders/render_%04d%02d%02d_%02d%02d%02d",
        t->tm_year + 1900, t->tm_mon + 1, t->tm_mday,
        t->tm_hour, t->tm_min, t->tm_sec);
    mkdir(MacroBotActiveRenderDir, 0777);
}
void CaptureRenderFrame(uint32_t frameIndex) {
    if (!CaptureScreenshot) return;
    char filename[512];
    snprintf(filename, sizeof(filename),
        "%s/frame_%06u.png", MacroBotActiveRenderDir, frameIndex);
    
    LOGI("Capturing frame %u to %s", frameIndex, filename);
    
    monoString* str = CreateIl2cppString(filename);
    if (str) {
        ((void (*)(monoString*, void*))CaptureScreenshot)(str, nullptr);
    } else {
        LOGE("Failed to create il2cpp string for path!");
    }
}
void AssembleRenderVideo() {
    int w = Screen_get_width  ? Screen_get_width()  : 1920;
    int h = Screen_get_height ? Screen_get_height() : 1080;
    char cmd[1024];
    snprintf(cmd, sizeof(cmd),
        "/sdcard/Download/Annette/ffmpeg -y -framerate 60 -i %s/frame_%%06d.png "
        "-c:v libx264 -preset fast -crf 18 "
        "-vf scale=%d:%d -pix_fmt yuv420p "
        "%s/output.mp4 &",
        MacroBotActiveRenderDir, w, h, MacroBotActiveRenderDir);
    system(cmd);
    LOGI("Render video assembly started: %s/output.mp4", MacroBotActiveRenderDir);
}
void (*old_CharacterMotor_Update)(void *instance);
void CharacterMotor_Update(void *instance) {
    if (!instance) {
        old_CharacterMotor_Update(instance);
        return;
    }
    PlayerGlobalInstance = instance;
    void* playerTr = get_transform(instance);
    Vector3 currentPos = get_position(playerTr);
    Quaternion currentRot = get_rotation(playerTr);
    void* PlayerController = *(void **)((uint64_t)instance + 0x30);
    void* PlayerConfig     = *(void **)((uint64_t)instance + 0x18);
    if (PlayerController) {
        set_radius(PlayerController, Underground ? INFINITY : 2.0f);
    }
    if (PlayerConfig) {
        float* speed1 = (float*)((uint64_t)PlayerConfig + 0x28);
        float* speed2 = (float*)((uint64_t)PlayerConfig + 0x2C);
        if (SpeedMania) {
            *speed1 = 9999.0f;
            *speed2 = 9999.0f;
        } else {
            *speed1 = 220.0f;
            *speed2 = 179.0f;
        }
    }
    Vector3 Destination = currentPos;
    float currentElapsed = get_ElapsedRunTime(instance);
    bool startedNewRun = currentElapsed < lastElapsedRunTime;
    lastElapsedRunTime = currentElapsed;
    ElapsedRunTime = currentElapsed;
    float unscaledDelta =
        get_unscaledDeltaTime
            ? get_unscaledDeltaTime(instance)
            : get_deltaTime(instance) / ((timescalevalue != 0.0f) ? timescalevalue : 1.0f);
    if (MacroBotSaveRequested) {
        SaveMacroBotRecording();
        MacroBotSaveRequested = false;
    }
    if (MacroBotLoadRequested) {
        if (LoadMacroBotRecording()) {
            SetSeedsInput = MacroBotRecordedSeed;
        }
        MacroBotLoadRequested = false;
    }
    if (MacroBotClearRequested) {
        MacroBotInputs.clear();
        MacroBotSnapshots.clear();
        MacroBotFrameCounter = 0;
        MacroBotTotalFrames = 0;
        MacroBotRecordedSeed = 0;
        MacroBotClearRequested = false;
    }
    if (MacroBotRenderRequested) {
        if (LoadMacroBotRecording()) {
            SetSeedsInput = MacroBotRecordedSeed;
            PrepareRenderDirectory();
            MacrobotRenderMode = true;
            MacrobotPlaybackMode = true;
            MacrobotRecordingMode = false;
            MacroBotRenderFrameIndex = 0;
            MacroBotRenderComplete = false;
            if (set_targetFrameRate) set_targetFrameRate(60);
        }
        MacroBotRenderRequested = false;
    }
    if (MacrobotRecordingMode && MacrobotPlaybackMode)
        MacrobotPlaybackMode = false;
    if (MacrobotRecordingMode)
    {
        if (!wasRecordingLastFrame || startedNewRun)
        {
            MacroBotInputs.clear();
            MacroBotSnapshots.clear();
            MacroBotInputs.reserve(5000);
            MacroBotSnapshots.reserve(36000);
            MacroBotFrameCounter = 0;
            MacroBotRecordedSeed = CurrentSeed;
            memset(MacroBotPendingInput, 0, sizeof(MacroBotPendingInput));
        }
        MacroBotFrameCounter++;
        for (uint8_t i = 0; i < 5; i++) {
            if (MacroBotPendingInput[i]) {
                MacroBotInputs.push_back({MacroBotFrameCounter, i});
                MacroBotPendingInput[i] = false;
            }
        }
        MacroBotTotalFrames = MacroBotFrameCounter;
    }
    if (MacrobotPlaybackMode)
    {
        if (!wasPlayingLastFrame || startedNewRun)
        {
            MacroBotFrameCounter = 0;
            MacroBotPlaybackInputIdx = 0;
            MacroBotPlaybackSnapIdx = 0;
            MacroBotDriftAmount = 0.0f;
            if (MacroBotRecordedSeed != 0) {
                SetSeedsInput = MacroBotRecordedSeed;
            }
        }
        MacroBotFrameCounter++;
        // Fire all inputs scheduled for this frame
        while (MacroBotPlaybackInputIdx < MacroBotInputs.size())
        {
            auto& inp = MacroBotInputs[MacroBotPlaybackInputIdx];
            if (inp.frame > MacroBotFrameCounter) break;
            if (inp.frame == MacroBotFrameCounter) {
                switch (inp.action) {
                    case 0: Jump(instance); break;
                    case 1: Dive(instance); break;
                    case 2: ChangeLane(instance, -1); break;
                    case 3: ChangeLane(instance, 1); break;
                    case 4:
                        if (EventInstance) SpawnHoverboard(EventInstance);
                        break;
                }
            }
            MacroBotPlaybackInputIdx++;
        }
        if (MacrobotRenderMode && CaptureScreenshot) {
            CaptureRenderFrame(MacroBotRenderFrameIndex);
            MacroBotRenderFrameIndex++;
        }
        if (MacroBotFrameCounter >= MacroBotTotalFrames && MacroBotTotalFrames > 0) {
            MacrobotPlaybackMode = false;
            if (set_targetFrameRate) set_targetFrameRate(-1);
            if (MacrobotRenderMode) {
                MacrobotRenderMode = false;
                MacroBotRenderComplete = true;
                AssembleRenderVideo();
            }
        }
    }
    wasRecordingLastFrame = MacrobotRecordingMode;
    wasPlayingLastFrame  = MacrobotPlaybackMode;
    static float lastAutoSwipeTime = 0.0f;
    if (ChaosAutoSwipe) {
        if (currentElapsed - lastAutoSwipeTime >= 3.0f) {
            lastAutoSwipeTime = currentElapsed;
            int r = rand() % 4;
            if (r == 0) Jump(instance);
            else if (r == 1) Dive(instance);
            else if (r == 2) ChangeLane(instance, -1);
            else if (r == 3) ChangeLane(instance, 1);
        }
    }
    if (isLocalPlayerSizeX || isLocalPlayerSizeY || isLocalPlayerSizeZ) {
        set_localScale(playerTr, Vector4(isLocalPlayerSizeX, isLocalPlayerSizeY, isLocalPlayerSizeZ));
    }
    if (PlayerRotation) {
        Vector3 PRotation = Vector3(RPlayerY, RPlayerZ, RPlayerX);
        Quaternion PlayerRotationQ = EulerAngles(PRotation.X, PRotation.Y, PRotation.Z);
        set_rotation(playerTr, PlayerRotationQ);
    }
    if (TeleportToPostionQuick) {
        Teleport(instance, Vector3(PlayerPosXInput, PlayerPosYInput, PlayerPosZInput));
        TeleportToPostionQuick = false;
    }
    if (Teleport500m) {
        Teleport(instance, Vector3(Destination.X, Destination.Y + 200, DestinationBonus));
        Teleport500m = false;
    }
    if (TeleportBoundaryLeft) {
        Teleport(instance, Vector3(-40.0f, Destination.Y, Destination.Z));
        TeleportBoundaryLeft = false;
    }
    if (TeleportBoundaryRight) {
        Teleport(instance, Vector3(40.0f, Destination.Y, Destination.Z));
        TeleportBoundaryRight = false;
    }
    if (TeleportBetweenLeft) {
        Teleport(instance, Vector3(-10.0f, Destination.Y, Destination.Z));
        TeleportBetweenLeft = false;
    }
    if (TeleportBetweenRight) {
        Teleport(instance, Vector3(10.0f, Destination.Y, Destination.Z));
        TeleportBetweenRight = false;
    }
    if (IsNoclipEnabled) {
        Noclip(instance, false);
    } else {
        Noclip(instance, true);
    }
    if (FrameAdvance && !isAdvance) {
        set_timescale(0);
    }
    if (isAdvance) {
        set_timescale(ForwardFramesSlider);
        isAdvance = false;
    }
    if (ChallengeOne) {
        if (ElapsedRunTime == 0.0f) {
            timescalevalue = 1.0f;
        } else {
            timescalevalue = 1.0f + ElapsedRunTime * 0.01f;
        }
    }
    if (PlayerConfig) {
        *(float *)((uint64_t)PlayerConfig + 0x2C) = (PlayerFinalTargetSpeed != 0) ? 0.0001f : 179.0f;
        float coyote = (PlayerCoyoteTime != 0.0f) ? PlayerCoyoteTime : 0.15f;
        *(float *)((uint64_t)PlayerConfig + 0x54) = coyote;
        *(bool *)((uint64_t)PlayerConfig + 0x48) = NoBoundaryLimit;
        *(float *)((uint64_t)PlayerConfig + 0x44) = NoLaneChangeDelay ? 0.0f : 1.5f;
    }
    *(bool *)((uint64_t)instance + 0x141) = (DisableBoundaryImpact || GodModeV1);
    if (AutoJump) Jump(instance);
    if (AutoDive) Dive(instance);
    if (AutoLeft) ChangeLane(instance, -1);
    if (AutoRight) ChangeLane(instance, 1);
    if (SmartAutoDodge && Physics_Raycast_Hit != nullptr && get_position != nullptr && get_rotation != nullptr) {
        static int dodgeCooldown = 0;
        if (dodgeCooldown > 0) {
            dodgeCooldown--;
        } else {
            void* pTr = get_transform(instance);
            Vector3 pos = get_position(pTr);
            Quaternion rot = get_rotation(pTr);
            Vector3 fwd = Quaternion_Forward(rot);
            fwd.Y = 0.0f; 
            fwd = Normalize(fwd);
            float heights[] = {1.0f, 0.5f, 1.5f};
            bool dodged = false;
            for (int h = 0; h < 3; h++) {
                Vector3 origin = pos;
                origin.Y += heights[h];
                RaycastHit hit;
                if (Physics_Raycast_Hit(origin, fwd, &hit, 50.0f)) {
                    void* collider = RaycastHit_get_collider(&hit);
                    if (collider) {
                        void* gameObject = Component_get_gameObject(collider);
                        if (gameObject) {
                            monoString* mName = Object_get_name(gameObject);
                            if (mName) {
                                std::u16string ss((char16_t*)mName->getChars(), mName->getLength());
                                std::string objName = utf16le_to_utf8(ss);
                                for (size_t i = 0; i < objName.length(); i++) {
                                    if (objName[i] >= 'A' && objName[i] <= 'Z') {
                                        objName[i] += 32;
                                    }
                                }
                                LOGI("AutoDodge Raycast Hit (Height %.1f): %s", heights[h], objName.c_str());
                                if (objName.find("train_ramp") != std::string::npos || objName.find("coin") != std::string::npos || objName.find("magnet") != std::string::npos || objName.find("pogostick") != std::string::npos || objName.find("supersneaker") != std::string::npos) {
                                    // Ignore
                                } else if (objName.find("blocker_roll") != std::string::npos) {
                                    LOGI("AutoDodge: Diving!");
                                    Dive(instance);
                                    dodgeCooldown = 40;
                                    dodged = true;
                                    break;
                                } else if (objName.find("blocker_jump") != std::string::npos || objName.find("bush") != std::string::npos || objName.find("blocker_standard") != std::string::npos) {
                                    LOGI("AutoDodge: Jumping!");
                                    Jump(instance);
                                    dodgeCooldown = 40;
                                    dodged = true;
                                    break;
                                } else if (objName.find("train") != std::string::npos || objName.find("dumpster") != std::string::npos || objName.find("lightsignal") != std::string::npos || objName.find("pillars") != std::string::npos || objName.find("barrier") != std::string::npos) {
                                    LOGI("AutoDodge: Changing Lane!");
                                    if (pos.X > -0.5f && pos.X < 0.5f) {
                                        ChangeLane(instance, -1);
                                    } else if (pos.X <= -0.5f) {
                                        ChangeLane(instance, 1);
                                    } else if (pos.X >= 0.5f) {
                                        ChangeLane(instance, -1);
                                    }
                                    dodgeCooldown = 40;
                                    dodged = true;
                                    break;
                                } else {
                                    LOGI("AutoDodge: Unrecognized, ignored.");
                                }
                            }
                        }
                    }
                }
            }
            if (!dodged) dodgeCooldown = 5;
        }
    }
    if (FreezePlayer || Freecam) {
        return;
    }
    if (EventInstance != NULL && !goldenActivated)
    {
        if (GoldenStartType == 1)
        {
            SpawnMagnet(EventInstance);
            SpawnSuperSneakers(EventInstance);
            SpawnDoubleScore(EventInstance);
            SpawnHoverboard(EventInstance);
            SpawnMystery(EventInstance);
            SpawnJetPack(EventInstance);
        }
        if (GoldenStartType == 2)
        {
            SpawnMagnet(EventInstance);
            SpawnSuperSneakers(EventInstance);
            SpawnDoubleScore(EventInstance);
            SpawnHoverboard(EventInstance);
            SpawnMystery(EventInstance);
        }
        goldenActivated = true;
    }
    old_CharacterMotor_Update(instance);
    // Post-physics: record snapshot (recording) or correct position (playback)
    if (MacrobotRecordingMode) {
        void* pTr = get_transform(instance);
        MacroBotSnapshot snap;
        snap.frame = MacroBotFrameCounter;
        snap.position = get_position(pTr);
        snap.rotation = get_rotation(pTr);
        MacroBotSnapshots.push_back(snap);
        MacroBotTotalFrames = MacroBotFrameCounter;
    }
    if (MacrobotPlaybackMode) {
        void* pTr = get_transform(instance);
        while (MacroBotPlaybackSnapIdx < MacroBotSnapshots.size()) {
            auto& snap = MacroBotSnapshots[MacroBotPlaybackSnapIdx];
            if (snap.frame > MacroBotFrameCounter) break;
            if (snap.frame == MacroBotFrameCounter) {
                Vector3 currentP = get_position(pTr);
                float dx = snap.position.X - currentP.X;
                float dy = snap.position.Y - currentP.Y;
                float dz = snap.position.Z - currentP.Z;
                MacroBotDriftAmount = sqrtf(dx*dx + dy*dy + dz*dz);
                set_localPosition(pTr, snap.position);
                set_rotation(pTr, snap.rotation);
            }
            MacroBotPlaybackSnapIdx++;
        }
    }
}
void (*orig_OnSequenceCompleted)(void* instance);
void OnSequenceCompleted_Hooked(void* instance) {
    if (prepareRouteNextMap) {
        if (SetSeedsInput == 0) {
            SeedLockedThisRun = false;
        }
        PrepareRoute(instance);
        prepareRouteNextMap = false;
    }
    orig_OnSequenceCompleted(instance);
}
void (*orig_GetFeaturedOrBuiltInCityID)(void* instance); 
void GetFeaturedOrBuiltInCityID_Hooked(void* instance) {
    if (instance && !ThemeSystemInstance) {
        ThemeSystemInstance = instance;
    }
    return orig_GetFeaturedOrBuiltInCityID(instance);
}
void(*orig_Kill)(void* instance, DeathCause cause);
void Kill_Hooked(void* instance, DeathCause cause) {
    if (instance != NULL) {
        if (CityChangePending || KillPending) {
            return;
        }
        if (GodModeV2) {
            return;
        }
        if (RandomCityOnDeath && ThemeSystemInstance) {
            CityChangePending = true;
            KillPending = true;
            KillPendingInstance = instance;
            int totalCities = static_cast<int>(CITY_SHENZHEN) + 1;
            SelectedCity = static_cast<City>(rand() % totalCities);
            const char* cityName = GetCityName(SelectedCity);
            LoadCityAsync(ThemeSystemInstance, CreateIl2cppString(cityName));
            return;
        }
        orig_Kill(instance, cause);
    }
}
void (*old_AppManagers_Update)(void *instance);
void AppManagers_Update(void *instance) {
    if (ShowFPS && get_unscaledDeltaTime) {
        float unscaledDt = get_unscaledDeltaTime(nullptr);
        if (unscaledDt > 0.0f) {
            fpsTimeAccumulator += unscaledDt;
            fpsFrames++;
            if (fpsTimeAccumulator >= 0.5f) {
                currentFPS = (float)fpsFrames / fpsTimeAccumulator;
                fpsFrames = 0;
                fpsTimeAccumulator = 0.0f;
            }
        }
    }
    if (instance == nullptr) {
        old_AppManagers_Update(instance);
        return;
    }
    if (pendingRigReset && CameraRigController)
    {
        OnStartRig(CameraRigController);
        OnResetRig(CameraRigController);
        pendingRigReset = false;
    }
    if (EnableKeyboardSupport && EndRunSlice && !IsPlayerActive && !PauseSlice) {
        if (hook_GetKey(KeyCode_Space)) {
            StartRun(EndRunSlice);
        }
    }
    if (RunStateCountdown) {
        GameCountdownTime = *(float*)((uint64_t)RunStateCountdown + 0x4C);
    }
    if (PlayerGlobalInstance != NULL) {
        IsPlayerActive = get_IsActive(PlayerGlobalInstance);
    }
    if (Freecam) {
        SetBend(instance, { 0.0f, 0.0f });
    }
    else if (CurvedCamera) {
        if (AutoBendSwitch) AutoBend();
        SetBend(instance, { CurveX, CurveY });
    }
    else {
        SetBend(instance, { -0.0005f, -0.0003f });
    }
    if (!ageBypassDone)
    {
        if (AgeSelectionInstance)
        {
            UpdateSelection(AgeSelectionInstance, 69420);
            set_Age(AgeSelectionInstance, 69420);
            IsAgeSet = true;
        }
        if (AgeGateHandler && IsAgeSet)
        {
            HandleAgeConfirmed(AgeGateHandler);
            AgeConfirmed = true;
        }
        if (DataHandlingHandler && AgeConfirmed)
        {
            OkButtonPressed(DataHandlingHandler); 
            DataHandlingContinued = true;   
        }
        if (DataConsentHandler && DataHandlingContinued)
        {
            AcceptConsent(DataConsentHandler);
            ageBypassDone = true;
        }
    }   
    void* WordHuntInst = nullptr;
    if (((uint64_t)instance + 0x20) != 0) {
        WordHuntInst = *(void **)((uint64_t)instance + 0x20);
    }
    if (InstantLetterPickupButton && WordHuntInst) {
        WordHuntLetterPickedUp(WordHuntInst);
        InstantLetterPickupButton = false;
    }
    if (SetSeedsInput != lastSeedsValue) {
        lastSeedsValue = SetSeedsInput;
        if (PrepareRoute) PrepareRoute(instance);
    }
    if (KillPending && KillPendingInstance) {
        BypassKillHook = true;
        orig_Kill(KillPendingInstance, KillPendingCause);
        BypassKillHook = false;
        KillPending = false;
        KillPendingInstance = nullptr;
        CityChangePending = false;
    }
    if (ChangeGUIColor) {
        set_Color(SoildColorMaterial, ColorGui);
    }
    if (RainbowGUIColor) {
        UpdateGuiRainbowColor();
        set_Color(SoildColorMaterial, ColorGui);
    }
    if (CityChangePending) {
        uint64_t now = GetTimeMs();
        if (now - CityChangeStartTime > 5000) {
            if (KillPendingInstance) {
                BypassKillHook = true;
                orig_Kill(KillPendingInstance, KillPendingCause);
                BypassKillHook = false;
            }
            KillPending = false;
            KillPendingInstance = nullptr;
            CityChangePending = false;
        }
    }
    if (IsChangeCity) {
        const char* cityName = GetCityName(SelectedCity);
        if (ThemeSystemInstance && cityName) {
            LoadCityAsync(ThemeSystemInstance, CreateIl2cppString(cityName));
            if (SettingsModel && SetSelectedMusic) {
                const char* musicKey = GetCityMusicKey(SelectedCity);
                if (musicKey) {
                    SetSelectedMusic(SettingsModel, CreateIl2cppString(musicKey));
                    }
                }
            prepareRouteNextMap = true;
            IsChangeCity = false;
        }
    }
    if (setfpsvalue != 0) set_targetFrameRate(setfpsvalue);
    if (SyncAudioWithTimescale && timescalevalue != 0.0f) {
        if (MusicSource) set_pitch(MusicSource, timescalevalue);
        if (CharacterAudioSource1) set_pitch(CharacterAudioSource1, timescalevalue);
        if (CharacterAudioSource2) set_pitch(CharacterAudioSource2, timescalevalue);
        if (CharacterAudioSource3) set_pitch(CharacterAudioSource3, timescalevalue);
    }
    else if (timescaleaudio && ChangeAudioSpeed) {
        if (MusicSource) set_pitch(MusicSource, timescaleaudio);
        if (CharacterAudioSource1) set_pitch(CharacterAudioSource1, timescaleaudio);
        if (CharacterAudioSource2) set_pitch(CharacterAudioSource2, timescaleaudio);
        if (CharacterAudioSource3) set_pitch(CharacterAudioSource3, timescaleaudio);
    }
    static bool wasFogEnabled = false;
    static bool fogOffTriggeredOnce = false;
    if (EnableFog) {
        UpdateRainbowColor();
        SetFog(true);
        SetFogColor(SetColorFog);
        SetSDistance(FogS);
        SetEDistance(FogE);
        wasFogEnabled = true;
        fogOffTriggeredOnce = false;
    }
    else {
        if (wasFogEnabled && !fogOffTriggeredOnce) {
            fogOffTriggeredOnce = true;
        }
        else if (fogOffTriggeredOnce) {
            SetFog(false);
            wasFogEnabled = false;
        }
    }
    static void* Slice = nullptr;
    static monoString* cachedSliceRunStr = nullptr;
    if (SliceManager && HideGUISwitch) {
        if (!cachedSliceRunStr) cachedSliceRunStr = CreateIl2cppString("slice_Run");
        void* currentSlice = GetActiveSlice(SliceManager, cachedSliceRunStr);
        if (currentSlice && currentSlice != Slice) {
            HideSlice(SliceManager, currentSlice, nullptr, nullptr);
            Slice = currentSlice;
        }
    } else {
        Slice = nullptr;
    }
    float autoValue = (FastReset || InstantLeave) ? 0.0f :
                      UnlimitedReviveTime ? INFINITY : 8.0f;
    float finalValue = (ReviveTime != 0.0f) ? ReviveTime : autoValue;
    if (ReviveTimeData) {
        uint64_t addr = (uint64_t)ReviveTimeData + 0x10;
        if (addr != 0) *(float *)addr = finalValue;
    }
    old_AppManagers_Update(instance);
}
int (*old_get_Seeds)(void* instance);
int new_get_Seeds(void *instance) {
    if (instance != NULL) {
        if (SetSeedsInput != 0) {
            CurrentSeed = SetSeedsInput;
            SeedLockedThisRun = true;
            SeedsDisplay = SetSeedsInput;
            return SetSeedsInput;
        }
        if (SetSeedsInput == 0) {
            int original = old_get_Seeds(instance);
            CurrentSeed = original;
            SeedsDisplay = original;
            return original;
        }
    }
    return old_get_Seeds(instance);
}
void (*old_RunStarted)(void* instance);
void RunStarted(void* instance) {
    if (instance != NULL) {
        if (PlayerGlobalInstance != NULL) {
            if (TeleportToPositionOnNewRun) {
                Teleport(PlayerGlobalInstance, Vector3(PlayerPosXInput, PlayerPosYInput, PlayerPosZInput));
            }
        }   
        if (LegacyMusicMechanic) {
            set_time(MusicSource, 0.0f);
        }             
    }
    old_RunStarted(instance);
}
bool (*old_get_CanJump)(void *instance);
bool get_CanJump(void *instance) {
    if (instance != NULL && InfiniteJumps) {
          return true;
    }
    return old_get_CanJump(instance);
}
void (*old_Stumble)(void *instance, int cause);
void Stumble(void *instance, int cause) {
    if (!old_Stumble) return;
    if (instance && (GodModeV5 || IsStumble)) {
        return;
    }
    old_Stumble(instance, cause);
}
bool (*old_ApplyGravity)(void *instance);
bool ApplyGravity(void *instance) {
    if (instance != NULL && IsApplyGravity) {
          return false;
    }
    return old_ApplyGravity(instance);
}
bool (*old_CancelLaneChanging)(void *instance);
bool CancelLaneChanging(void *instance) {
    if (instance != NULL && ClipIntoTrains) {
          return false;
    }
    return old_CancelLaneChanging(instance);
}
bool DirtTrailGlitch = false;
bool (*old_HandleRollingEnded)(void* instance);
bool HandleRollingEnded(void* instance) {
    if (instance != NULL && DirtTrailGlitch) {
        return true;
    }
    return old_HandleRollingEnded(instance);
}
float (*old_get_MaxSpeed)(void* instance);
float get_MaxSpeed(void* instance) {
    if (instance != NULL && PlayerFinalTargetSpeed != 0.0f) {
        return (float) PlayerFinalTargetSpeed;
    }
    return old_get_MaxSpeed(instance);
}
float (*old_get_Gravity)(void* instance);
float get_Gravity(void* instance) {
    if (instance != NULL && PlayerGravity != 0.0f) {
        return (float) PlayerGravity;
    }
    return old_get_Gravity(instance);
}
float (*old_get_JumpHeight)(void* instance);
float get_JumpHeight(void* instance) {
    if (instance != NULL && PlayerJumpHeight != 0.0f) {
        return (float) PlayerJumpHeight;
    }
    return old_get_JumpHeight(instance);
}
float (*old_get_AirJumpHeight)(void* instance);
float get_AirJumpHeight(void* instance) {
    if (instance != NULL && PlayerAirJumpHeight != 0.0f) {
        return (float) PlayerAirJumpHeight;
    }
    return old_get_AirJumpHeight(instance);
}
float (*old_get_ColliderHeight)(void* instance);
float get_ColliderHeight(void* instance) {
    if (instance != NULL && PlayerColliderHeight != 0.0f) {
        return (float) PlayerColliderHeight;
    }
    return old_get_ColliderHeight(instance);
}
float (*old_get_DiveSpeed)(void* instance);
float get_DiveSpeed(void* instance) {
    if (instance != NULL && PlayerJumpDiveVelocityY != 0.0f) {
        return (float) PlayerJumpDiveVelocityY;
    }
    return old_get_DiveSpeed(instance);
}
int PlayerJumpLimit;
int (*old_get_JumpLimit)(void *instance);
int get_JumpLimit(void *instance) {
    if (instance != NULL && PlayerJumpLimit > 0) {
          return PlayerJumpLimit;
    }
    return old_get_JumpLimit(instance);
}
int SetScoreInput;
int (*old_get_BaseMultiplier)(void *instance);
int get_BaseMultiplier(void *instance) {
    if (instance != NULL && SetScoreInput > 0) {
        return (int) SetScoreInput;
    }
    return old_get_BaseMultiplier(instance);
}
Vector3 GetDefaultScale(void* instance)
{
    auto it = defaultScales.find(instance);
    if (it != defaultScales.end())
        return it->second;
    Vector3 current = get_localScale(get_transform(instance));
    defaultScales[instance] = current;
    return current;
}
void (*old_Update_CharacterGraphics)(void *instance);
void Update_CharacterGraphics(void *instance)
{
    if (!instance) {
        old_Update_CharacterGraphics(instance);
        return;
    }
    old_Update_CharacterGraphics(instance);
    void* PlayerAnimator = *(void **)((uint64_t)instance + 0x18);
    void* tr = get_transform(instance);
    if (!tr) return;
    Vector3 defaultScale = GetDefaultScale(instance);
    bool isMenuCharacter = (instance == _menucharacterGraphics);
    float sx = isLocalPlayerSizeX;
    float sy = isLocalPlayerSizeY;
    float sz = isLocalPlayerSizeZ;
    if (isMenuCharacter)
    {
        if (sx == 0 || sx == 1) sx = 1.1f;
        if (sy == 0 || sy == 1) sy = 1.1f;
        if (sz == 0 || sz == 1) sz = 1.1f;
    }
    else
    {
        if (sx == 0) sx = defaultScale.X;
        if (sy == 0) sy = defaultScale.Y;
        if (sz == 0) sz = defaultScale.Z;
    }
    set_localScale(tr, Vector4(sx, sy, sz));
    if (isSpinbotX || isSpinbotY || isSpinbotZ) {
        RotateXYZ(tr,
            isSpinbotX ? isSpinbotSpeedValueX : 0.0f,
            isSpinbotY ? isSpinbotSpeedValueY : 0.0f,
            isSpinbotZ ? isSpinbotSpeedValueZ : 0.0f
        );
    }
    if (isSpinbotCrazy){
        RotateXYZ(tr, 50.0f, 180.0f, 360.0f);
    }
    if (AnimationSpeedValue != previousAnimationSpeed && PlayerAnimator) {
        SetAnimationSpeed(PlayerAnimator, AnimationSpeedValue);
        previousAnimationSpeed = AnimationSpeedValue;
    }
    if (PlayerRotation) {
        Vector3 PRotation = Vector3(RPlayerY, RPlayerZ, RPlayerX);
        Quaternion PlayerRotationQ = EulerAngles(PRotation.X, PRotation.Y, PRotation.Z);
        set_rotation(tr, PlayerRotationQ);
    }
    SoildColorMaterial = get_defaultMaterial(instance);
    switch (melValue)
    {
        case 0:
            ResetMaterials(instance);
            break;
        case 1:
            if (SoildColorMaterial)
                SetMaterials(instance, SoildColorMaterial);
            break;
        case 2:
            SetMaterials(instance, nullptr);
            break;
        default:
            ResetMaterials(instance);
            break;
    }
    bool effectiveInvisible = InvisiblePlayer || 
                              PlayAsPoliceman || 
                              (firstPerson && IsPlayerActive);
    if (effectiveInvisible != prev_InvisiblePlayer) {
        SetRenderersEnabled(instance, !effectiveInvisible);
        prev_InvisiblePlayer = effectiveInvisible;
    }
}
void (*old_OnRoll)(void *instance);
void OnRoll(void *instance) {
    if (instance != NULL && FreezeAnimations) {
        return;
    }
    return old_OnRoll(instance);
}
void (*old_OnDive)(void *instance);
void OnDive(void *instance) {
    if (instance != NULL) {
        if (NoAnimations || FreezeAnimations) {
            return;
        }
    }
    return old_OnDive(instance);
}
void (*old_OnLand)(void *instance);
void OnLand(void *instance) {
    if (instance != NULL && FreezeAnimations) {
        return;
    }
    return old_OnLand(instance);
}
void (*old_SetRunSpeed)(void *instance, float value);
void SetRunSpeed(void *instance, float value) {
    if (instance != NULL && FreezeAnimations) {
        old_SetRunSpeed(instance, -1.0f);
        return;
    }
    return old_SetRunSpeed(instance, value);
}
void (*old_OnFallStarted)(void *instance);
void OnFallStarted(void *instance) {
    if (instance != NULL && NoAnimations) {
        return;
    }
    return old_OnFallStarted(instance);
}
void (*old_OnDoubleJump)(void *instance);
void OnDoubleJump(void *instance) {
    if (instance != NULL && NoAnimations) {
        return;
    }
    return old_OnDoubleJump(instance);
}
void (*old_OnJump)(void *instance);
void OnJump(void *instance) {
    if (instance != NULL && NoAnimations) {
        return;
    }
    return old_OnJump(instance);
}
void (*old_OnLaneChanged)(void *instance, int value);
void OnLaneChanged(void *instance, int value) {
    if (instance != NULL && NoAnimations) {
            return;
    }
    old_OnLaneChanged(instance, value);
}
bool IsApplyOverride = false;
void (*old_ApplyOverride)(void *instance, void *animator, void *defaultController);
void ApplyOverride(void *instance, void *animator, void *defaultController) {
    if (instance != NULL && IsApplyOverride) {
        return;
    }
    old_ApplyOverride(instance, animator, defaultController);
}
bool NoAnimationRandomness = false;
int (*old_GetRandomAnimation)(void *instance, void *syboRandom);
int GetRandomAnimation(void *instance, void *syboRandom) {
    if (instance != NULL && NoAnimationRandomness) {
        return 0;
    }
    return old_GetRandomAnimation(instance, syboRandom);
}
bool NoStartRunTransition = false;
float PlayerStartRunTransition;
float (*old_OnStartRunTransition)(void *instance);
float OnStartRunTransition(void *instance) {
    if (instance != NULL) {
        if (NoStartRunTransition)
        return 0.0f;
        if (PlayerStartRunTransition > 0.0f && PlayerStartRunTransition <= 5.0f) {
            return PlayerStartRunTransition;
            }
        }
    return old_OnStartRunTransition(instance);
}
bool NoCharacterRotation = false;
void (*old_OnLaneChangeStarted)(void *instance, int value);
void OnLaneChangeStarted(void *instance, int value) {
    if (instance != NULL) {
        if ((NoCharacterRotation || isSpinbotX || isSpinbotY || isSpinbotZ || isSpinbotCrazy)) {
            return;
        }
        if (LaneChangeSpinbot) {
            old_OnLaneChangeStarted(instance, -2000);
            return;
        }
    }    
    old_OnLaneChangeStarted(instance, value);
}
float LaneChangeSpeed;
float LaneChangeSpeedFast;
float (*old_get_LaneChangeDuration)(void *instance);
float get_LaneChangeDuration(void *instance) { 
    if (instance != NULL) {
        if (LaneChangeSpeed > 0) {
            return LaneChangeSpeed;
        } else if (LaneChangeSpeedFast > 0) {
            return LaneChangeSpeedFast;
        }
        if (InstantLaneChange) {
        return 0.0f;
        }
    }
    return old_get_LaneChangeDuration(instance);
}
bool NoPlayerIncreaseSpeed = false;
void (*old_UpdateForwardSpeedTarget)(void *instance);
void UpdateForwardSpeedTarget(void *instance ) {
    if (instance != NULL && NoPlayerIncreaseSpeed) {
            return;
    }
    old_UpdateForwardSpeedTarget(instance);
}
float PlayerDizzyStarsHeight = 0.0f;
void (*old_Update_DizzyStarsEffectsController)(void *instance);
void Update_DizzyStarsEffectsController(void *instance) { 
if (instance != NULL) {    
    if (PlayerDizzyStarsHeight != 0) {
    *(float *)((uint64_t)instance + 0x18) = PlayerDizzyStarsHeight;
        }
    }
    old_Update_DizzyStarsEffectsController(instance);
}
float PlayerPickupRange = 2.2f;
void(*old_Update_PickupDetector)(void *instance);
void Update_PickupDetector(void *instance) {
    if (!old_Update_PickupDetector)
        return;
    if (!instance) {
        old_Update_PickupDetector(instance);
        return;
    }
    if (PlayerPickupRange > 0.0f && PlayerPickupRange < 1000.0f) {
        float range = PlayerPickupRange;
        if (range < 0.1f) range = 2.2f;
        *(float*)((uint64_t)instance + 0x38) = range;
    }
    void* graphicsController = *(void**)((uint64_t)instance + 0x20);
    if (!graphicsController) {
        old_Update_PickupDetector(instance);
        return;
    }
    void* effectsController = *(void**)((uint64_t)graphicsController + 0xE8);
    void* characterStumble  = *(void**)((uint64_t)graphicsController + 0xC8);
    _modelGraphics = *(void**)((uint64_t)graphicsController + 0xB8);
    if (effectsController)
        CharacterEffectsController = effectsController;
    if (characterStumble) {
        if (SelfElimation) {
            DeathCause cause = get_LastDeathCause(characterStumble);
            Kill(characterStumble, cause);
            SelfElimation = false;
        }
        if (PendingKill) {
            DeathCause cause = get_LastDeathCause(characterStumble);
            Kill(characterStumble, cause);
            PendingKill = false;
            PendingRestart = true;
        }
    }
    old_Update_PickupDetector(instance);
}
void (*old_PwpConstr)(void* _player);
void _PwpConstr(void* _player){
    if(_player != NULL){
        EventInstance = _player;
    }
    old_PwpConstr(_player);
}
void (*old_SyboInput)(void *_player);
void _SyboInput(void *_player) {
    if(_player != NULL && EventInstance != NULL) {
        if (EnableKeyboardSupport && IsPlayerActive && PlayerGlobalInstance && !PauseSlice  && (GameCountdownTime <= 0)) {
            if (hook_GetKey(KeyCode_Space)) {
                SpawnHoverboard(EventInstance);
            }
        }
        if(CoinsRush) {
            SpawnPogostick(EventInstance);
            SpawnMystery(EventInstance);
            SpawnMagnet(EventInstance);         
        }
        if(SpawnPowerUp) {
            if(PowerType == 0) {
                SpawnHoverboard(EventInstance);
            }
            if(PowerType == 1) {
                SpawnMagnet(EventInstance);
            }
            if(PowerType == 2) {
                SpawnJetPack(EventInstance);
            }
            if(PowerType == 3) {
                SpawnSuperSneakers(EventInstance);
            }
            if(PowerType == 4) {
                SpawnDoubleScore(EventInstance);
            }
            if(PowerType == 5) {
                SpawnPogostick(EventInstance);
            }
            if(PowerType == 6) {
                SpawnMystery(EventInstance);
            }
            SpawnPowerUp = false;
        }
        if (Freecam) {
            *(bool*)((uint64_t)_player + 0x48) = false;
        } else {
            *(bool*)((uint64_t)_player + 0x48) = true;
        }
    }
    old_SyboInput(_player);
}
void (*old_Update_CharacterInputController)(void *_player);
void Update_CharacterInputController(void *_player) {
    if (_player != NULL) {
        ShowSwipeCounter = *(int *)((uint64_t)_player + 0x20);
        int swipeDelta = ShowSwipeCounter - PreviousSwipeCounter;
        if (swipeDelta > 0) {
            auto now = Clock::now();
            swipeEvents.emplace_back(now, swipeDelta);
        }
        PreviousSwipeCounter = ShowSwipeCounter;
        auto now = Clock::now();
        auto elapsed = std::chrono::duration_cast<std::chrono::milliseconds>(now - lastUpdateTime).count();
        if (elapsed >= 50) {
            lastUpdateTime = now;
            auto oneSecondAgo = now - std::chrono::seconds(1);
            while (!swipeEvents.empty() && swipeEvents.front().first < oneSecondAgo) {
                swipeEvents.pop_front();
            }
            SwipePerSecond = 0;
            for (const auto& event : swipeEvents) {
                SwipePerSecond += event.second;
            }
            if (SwipePerSecond == 0 && !swipeEvents.empty()) {
                SwipePerSecond -= decayRate;
                if (SwipePerSecond < 0) SwipePerSecond = 0;
            }
        }
    }
    if (_player && EnableKeyboardSupport && PlayerGlobalInstance && !MacrobotPlaybackMode) {
        auto handleGesture = [&](GestureInputType gesture) {
        GestureInputType finalGesture = gesture;
            if (!HasStartEndTriggered) {
                if (finalGesture == GestureInputType::Up) {
                    JumpCount++;
                    if (MacrobotRecordingMode) RecordMacroBotInput(0);
                }
                else if (finalGesture == GestureInputType::Down) {
                    DiveCount++;
                    if (MacrobotRecordingMode) RecordMacroBotInput(1);
                }
                else if (finalGesture == GestureInputType::Left) {
                    LaneLeftCount++;
                    if (MacrobotRecordingMode) RecordMacroBotInput(2);
                }
                else if (finalGesture == GestureInputType::Right) {
                    LaneRightCount++;
                    if (MacrobotRecordingMode) RecordMacroBotInput(3);
                }
            }
            SyboInput_OnGestureInput(_player, finalGesture);
        };
        if (hook_GetKey(KeyCode_w) || hook_GetKey(KeyCode_UpArrow))
            handleGesture(GestureInputType::Up);
        if (hook_GetKey(KeyCode_s) || hook_GetKey(KeyCode_DownArrow))
            handleGesture(GestureInputType::Down);
        if (hook_GetKey(KeyCode_a) || hook_GetKey(KeyCode_LeftArrow))
            handleGesture(GestureInputType::Left);
        if (hook_GetKey(KeyCode_d) || hook_GetKey(KeyCode_RightArrow))
            handleGesture(GestureInputType::Right);
    }
    old_Update_CharacterInputController(_player);
}
bool (*old_CheckFrontalImpact)(void* instance, ImpactFrameState* impactState);
bool CheckFrontalImpact(void* instance, ImpactFrameState* impactState) {
    if (instance != NULL && GodModeV1) {
        return false; 
    }
    return old_CheckFrontalImpact(instance, impactState);
}
bool (*old_CheckSideImpact)(void* instance, ImpactFrameState* impactState);
bool CheckSideImpact(void* instance, ImpactFrameState* impactState) {
    if (instance != NULL && GodModeV1) {
        return false;
    }
    return old_CheckSideImpact(instance, impactState);
}
bool (*old_IsAutoReviveEnabled)(void *instance);
bool IsAutoReviveEnabled(void *instance) {
    if (instance != NULL && GodModeV3) {
          return true;
    }
    return old_IsAutoReviveEnabled(instance);
}
bool (*old_get_IsRunTutorialActive)(void *instance);
bool get_IsRunTutorialActive(void *instance) {
    if (instance != NULL && GodModeV4) {
          return true;
    }
    return old_get_IsRunTutorialActive(instance);
}
bool (*old_CanGetOverEdge)(void* instance, float frontalTopEdgeY, float characterHeight, Vector3* value);
bool CanGetOverEdge(void* instance, float frontalTopEdgeY, float characterHeight, Vector3* value) {
    if (instance != NULL && GodModeV5) {
        return true;
    }
    return old_CanGetOverEdge(instance, frontalTopEdgeY, characterHeight, value);
}
int (*old_GetCurrency)(void *instance, int type);
int GetCurrency(void *instance, int type)
{
    if (instance != NULL && UnlimitedEverything)
        return INT_MAX;
    return old_GetCurrency(instance, type);
}
bool (*old_CanAfford1)(void *instance, void *currencyValue);
bool CanAfford1(void *instance, void *currencyValue)
{
    if (instance != NULL && (UnlimitedEverything  || FreeAllProducts)) {
        return true;
    }
    return old_CanAfford1(instance, currencyValue);
}
bool (*old_CanAfford2)(void *instance, int currencyType, int amount);
bool CanAfford2(void *instance, int currencyType, int amount)
{
    if (instance != NULL && (UnlimitedEverything  || FreeAllProducts)) {
        return true;
    }
    return old_CanAfford2(instance, currencyType, amount);
}
void (*SetCurrency)(void* instance, int CurrencyType, int value);
void (*old_ProfileManagerUpdate)(void* instance);
void ProfileManagerUpdate(void* instance) {
    if (instance != nullptr) {
        void* ProfileModel = nullptr;
        void* WalletModel = nullptr;
        if ((uint64_t)instance + 0x90 != 0) {
            ProfileModel = *(void**)((uint64_t)instance + 0x90);
        }
        if (ProfileModel != nullptr) {
            WalletModel = *(void**)((uint64_t)ProfileModel + 0x18);
            SettingsModel = *(void**)((uint64_t)ProfileModel + 0x28);
        }
        if (WalletModel != nullptr && IsSetCurrencyValue) {
            SetCurrency(WalletModel, SetCurrencySelectedType, SetCurrencyValue);
            IsSetCurrencyValue = false;
        }
    }
    old_ProfileManagerUpdate(instance);
}
bool (*old_IsSkinOwned)(void *instance, void *skinId);
bool IsSkinOwned(void *instance, void *skinId) {
    if (instance != NULL) {
        if (UnlockAllCharactersAndSkins) {
        return true;
        }
    }
    return old_IsSkinOwned(instance, skinId);
}
bool (*old_IsOutfitLocked)(void *instance, void *outfitId);
bool IsOutfitLocked(void *instance, void *outfitId) {
    if (instance != NULL) {
        if (UnlockAllCharactersAndSkins) {
        return false;
        }
    }
    return old_IsOutfitLocked(instance, outfitId);
}
bool (*old_get_IsOwned)(void *instance);
bool get_IsOwned(void *instance) {
    if (instance != NULL) {
        if (UnlockAllCharactersAndSkins) {
        return true;
        }
    }
    return old_get_IsOwned(instance);
}
bool (*old_get_IsIAP)(void *instance);
bool get_IsIAP(void *instance) {
    if (instance != NULL && FreeShopping) {
          return false;
    }
    return old_get_IsIAP(instance);
}
bool (*old_IsFree)(void *instance);
bool IsFree(void *instance) {
    if (instance != NULL && FreeAllProducts) {
          return true;
    }
    return old_IsFree(instance);
}
bool (*old_get_IsTierCompleted)(void *instance);
bool get_IsTierCompleted(void *instance) {
    if (instance != NULL && UnlockAllAchievements) {
          return true;
    }
    return old_get_IsTierCompleted(instance);
}
bool (*old_IsProductOwned)(void *instance, void *product);
bool IsProductOwned(void *instance, void *product) {
    if (instance && PurchasedShop) {
        return true;
    }
    return old_IsProductOwned(instance, product);
}
void (*old_OnEnableTopRun)(void *instance);
void OnEnableTopRun(void *instance ) {
    if (instance != NULL && BreakTheTopRun) {
            return;
    }
    old_OnEnableTopRun(instance);
}
void (*old_HandleCoinsCollected)(void *instance, int value);
void HandleCoinsCollected(void *instance, int value) {
    if (instance != NULL && Always0Coins) {
        old_HandleCoinsCollected(instance, 0);
        return;
    }
    return old_HandleCoinsCollected(instance, value);
}
bool (*old_get_OwnsCoinDoubler)(void *instance);
bool get_OwnsCoinDoubler(void *instance) {
    if (instance != NULL && DoubleCoins) {
          return true;
    }
    return old_get_OwnsCoinDoubler(instance);
}
void (*old_AddCoins)(void *instance, int value);
void AddCoins(void *instance, int value) {
    if (instance != NULL && DoubleCoins) {
        old_AddCoins(instance, 2);
        return;
    }
    return old_AddCoins(instance, value);
}
int (*old_get_TotalCoins)(void *instance);
int new_get_TotalCoins(void *instance) {
    if (instance != NULL && EndRunCoins) {
          return EndRunCoins;
    }
    return old_get_TotalCoins(instance);
}
int (*old_get_CoinsPickedUp)(void *instance);
int get_CoinsPickedUp(void *instance) {
    if (instance != NULL && EndRunCoins) {
          return EndRunCoins;
    }
    return old_get_CoinsPickedUp(instance);
}
void (*old_IncreaseCost)(void *instance, bool value);
void IncreaseCost(void *instance, bool value) {
    if (instance != NULL && IsIncreaseCost) {
            return;
    }
    old_IncreaseCost(instance, value);
}
bool (*old_OnRevivedWithCurrency)(void *instance);
bool OnRevivedWithCurrency(void *instance) {
    if (instance != NULL && IsOnRevivedWithCurrency) {
            return true;
    }
    return old_OnRevivedWithCurrency(instance);
}
void (*old_Update_ReviveTimeData)(void *instance);
void Update_ReviveTimeData(void *instance ) {
    if (instance != NULL) {
        ReviveTimeData = instance;
    }
    old_Update_ReviveTimeData(instance);
}
void (*_UpdateEndRunSlice)(void *instance);
void UpdateEndRunSlice(void *instance)
{
    if (!instance) {
        _UpdateEndRunSlice(instance);
        return;
    }
    EndRunSlice = instance;
    void* newMenuCharacter = *(void**)((uint64_t)instance + 0x208);
    if (newMenuCharacter != _menuCharacter)
    {
        _menuCharacter = newMenuCharacter;
        if (_menuCharacter)
            _menucharacterGraphics = *(void**)((uint64_t)_menuCharacter + 0xC8);
        else
            _menucharacterGraphics = nullptr;
    }
    if (FastReset) {
        StartRun(instance);
        pendingRigReset = true;
    }    
    if (PendingRestart)
    {
        StartRun(instance);
        PendingRestart = false;
        PendingUIQuick = true;
        pendingRigReset = true;
    }
    _UpdateEndRunSlice(instance);
}
void (*_reviveEndScreenDelay)(void *instance);
void reviveEndScreenDelay(void *instance) {
    if (instance != NULL) {
        bool fast = FastReset || PendingUIQuick;
        float v24 = fast ? 0.0f : 1.0f;
        float v20 = fast ? 0.0f : 2.0f;
        *(float *)((uint64_t)instance + 0x24) = v24;
        *(float *)((uint64_t)instance + 0x20) = v20;
        PendingUIQuick = false;
    }
    _reviveEndScreenDelay(instance); 
}
void (*old_getDistance)(void *instance);
void new_getDistance(void *instance) {
    if (instance != NULL) {
        TotalCoins = get_TotalCoins(instance);
        if (CoinSpeedupChallenge) {
            if (TotalCoins == 0) {
                timescalevalue = 1.0f; 
                PreviousTotalCoins = 0;
            } else if (TotalCoins > PreviousTotalCoins) {
                int increase = TotalCoins - PreviousTotalCoins;
                timescalevalue += 0.1f * increase;
                PreviousTotalCoins = TotalCoins;
            }
        }
        if (CoinInstantLeave) {
        InstantLeave = true;
            if (TotalCoins == 0) {
                PreviousTotalCoins = 0;
            } else if (TotalCoins > PreviousTotalCoins) {
                PendingKill = true;
                PreviousTotalCoins = TotalCoins;
            }
        }
    }
    old_getDistance(instance);
}
void (*old_ReviveWithKeys)(void *instance);
void ReviveWithKeys(void *instance ) {
    if (instance != NULL && IsReviveWithKeys) {
            return;
    }
    old_ReviveWithKeys(instance);
}
int (*old_GetReviveCost)(void *instance, float value);
int GetReviveCost(void *instance, float value) {
    if (instance != NULL) {
        if (IsGetReviveCost) {
        return 0;
        }
        if (SetReviveCostInput > 0) {
            return SetReviveCostInput;
        }   
    }
    return old_GetReviveCost(instance, value);
}
void (*_NoDelay)(void *instance);
void NoDelay(void *instance) {
    if (instance != NULL) {
        if (IsNoDelayDismiss) {
            *(float *) ((uint64_t) instance + 0x1AC) = -1.0f;
        } else {
            *(float *) ((uint64_t) instance + 0x1AC) = 1.5f;
        }
        if ((EnableKeyboardSupport && instance) && IsPlayerActive == false) {
            if (hook_GetKey(KeyCode_Space)) {
                    ReviveWithKeysMethod(instance);
            }
        }  
    }
    return _NoDelay(instance);
}
void (*old_PauseButtonClicked)(void *instance);
void PauseButtonClicked(void *instance ) {
    if (instance != NULL && IsPauseButtonClicked) {
            return;
    }
    old_PauseButtonClicked(instance);
}
int (*old_GetCountdownTime)(void *instance);
int GetCountdownTime(void *instance) {
    if (instance != NULL) {
        return IsGetCountdownTime ? 0 : CountdownTime;
    }
    return old_GetCountdownTime(instance);
}
monoString *(*old_PlayerName)(void *instance);
monoString *PlayerName(void *instance) {
    if(instance!=NULL) {
        if (IsChangePlayerName) {
             monoString *ReturnValue = PlayerNameInput;
                  return ReturnValue;
        }
    }
return old_PlayerName(instance); 
}
monoString *(*old_Username)(void *instance);
monoString *Username(void *instance) {
    if(instance!=NULL) {
        if (IsChangeUsername) {
             monoString *ReturnValue = UsernameInput;
                  return ReturnValue;
        }
    }
return old_Username(instance); 
}
monoString *(*old_HoverboardName)(void *instance);
monoString *HoverboardName(void *instance) {
    if(instance!=NULL) {
        if (IsChangeHoverboardName) {
             monoString *ReturnValue = HoverboardNameInput;
                  return ReturnValue;
        }
    }
return old_HoverboardName(instance); 
}
monoString *(*old_HoverboardPowerName)(void *instance);
monoString *HoverboardPowerName(void *instance) {
    if(instance!=NULL) {
        if (IsChangeHoverboardPowerName) {
             monoString *ReturnValue = HoverboardPowerNameInput;
                  return ReturnValue;
        }
    }
return old_HoverboardPowerName(instance); 
}
monoString *(*old_CityName)(void *instance);
monoString *CityName(void *instance) {
    if(instance!=NULL) {
        if (IsChangeCityName) {
             monoString *ReturnValue = CityNameInput;
                  return ReturnValue;
        }
    }
return old_CityName(instance); 
}
monoString *(*old_MissionDescriptionName)(void *instance);
monoString *MissionDescriptionName(void *instance) {
    if(instance!=NULL) {
        if (IsChangeMissionDescription) {
             monoString *ReturnValue = MissionDescriptionInput;
                  return ReturnValue;
        }
    }
return old_MissionDescriptionName(instance); 
}
monoString *(*old_AchievementHeaderName)(void *instance);
monoString *AchievementHeaderName(void *instance) {
    if(instance!=NULL) {        
        if (IsChangeAchievementHeader) {  
             monoString *ReturnValue = AchievementHeaderInput;
                  return ReturnValue;
        }
    }
return old_AchievementHeaderName(instance); 
}
monoString *(*old_AchievementDescriptionName)(void *instance);
monoString *AchievementDescriptionName(void *instance) {
    if(instance!=NULL) {
        if (IsChangeAchievementDescription) {
             monoString *ReturnValue = AchievementDescriptionInput;
                  return ReturnValue;
        }
    }
    return old_AchievementDescriptionName(instance); 
}
monoString *(*old_WordHuntName)(void *instance);
monoString *WordHuntName(void *instance) {
    if(instance!=NULL) {
        if (IsChangeWordHunt) {
             monoString *ReturnValue = WordHuntInput;
                  return ReturnValue;
        }
    }
return old_WordHuntName(instance); 
}
monoString *(*old_CountryName)(void *instance);
monoString *CountryName(void *instance) {
    if(instance!=NULL) {
        if (IsChangeCountryName) {
             monoString *ReturnValue = CountryNameInput;
                  return ReturnValue;
        }
    }
return old_CountryName(instance); 
}
void (*_UpdateEndRunSequence)(void *instance);
void UpdateEndRunSequence(void *instance) {
    if (instance != NULL) {
        if (ResponsiveGUI) {
            *(float *) ((uint64_t) instance + 0x74) = 0.0f;
            *(float *) ((uint64_t) instance + 0x88) = 0.0f;
        } else {
            *(float *) ((uint64_t) instance + 0x74) = 1.0f;
            *(float *) ((uint64_t) instance + 0x88) = 1.0f;
        }
    }
    _UpdateEndRunSequence(instance); 
}
void (*old_Update_SliceManager)(void *instance);
void Update_SliceManager(void *instance) {
    if (instance != NULL) {
        SliceManager = instance;
    }
    old_Update_SliceManager(instance); 
}
bool (*old_PrepareBackgroundForView)(void* instance, void* view);
bool PrepareBackgroundForView(void* instance, void* view) {
    if (instance && IsPrepareBackgroundForView) {
        return false;
    }
    return old_PrepareBackgroundForView(instance, view);
}
void (*old_Show)(void* instance, int elementsVisibility);
void Show(void* instance, int elementsVisibility) {
    if (instance && IsShow) {
        return;
    }
    old_Show(instance, elementsVisibility);
}
void (*old_OnPopulateMesh)(void* instance, void* vh);
void OnPopulateMesh(void* instance, void* vh) {
    if (instance && IsOnPopulateMesh) {
        return;
    }
    old_OnPopulateMesh(instance, vh);
}
void (*old_set_Visible)(void *instance, bool value);
void set_Visible(void* instance, bool value) {
    if (instance && Isset_Visible) {
        old_set_Visible(instance, true);
        return;
    }
    old_set_Visible(instance, value);
}
void (*old_HandleOnChangeTrack)(void* instance, int direction);
void HandleOnChangeTrack(void* instance, int direction) {
    if (instance && IsHandleOnChangeTrack) {
        return;
    }
    old_HandleOnChangeTrack(instance, direction);
}
void (*old_HandleOnStumble)(void* instance, int cause);
void HandleOnStumble(void* instance, int cause) {
    if (instance && IsHandleOnStumble) {
        return;
    }
    old_HandleOnStumble(instance, cause);
}
void (*old_OnCoinPickedUp)(void* instance, bool isInAir);
void OnCoinPickedUp(void* instance, bool isInAir) {
    if (instance && IsOnCoinPickedUp) {
        return;
    }
    old_OnCoinPickedUp(instance, isInAir);
}
void (*old_OnNonCoinPickupPickedUp)(void* instance);
void OnNonCoinPickupPickedUp(void* instance) {
    if (instance && IsOnNonCoinPickupPickedUp) {
        return;
    }
    old_OnNonCoinPickupPickedUp(instance);
}
void (*old_OnHeadstartEngagedOrIncreased)(void* instance);
void OnHeadstartEngagedOrIncreased(void* instance) {
    if (instance && IsOnHeadstartEngagedOrIncreased) {
        return;
    }
    old_OnHeadstartEngagedOrIncreased(instance);
}
void (*old_OnScoreBoosterAdded)(void* instance);
void OnScoreBoosterAdded(void* instance) {
    if (instance && IsOnScoreBoosterAdded) {
        return;
    }
    old_OnScoreBoosterAdded(instance);
}
void (*old_PlayAudio)(void *instance, void *train);
void PlayAudio(void *instance, void *train) {
    if (instance && IsPlayAudio) {
        return;
    }
    old_PlayAudio(instance, train);
}
void (*old_SetMusicFilters)(void *instance, bool value);
void SetMusicFilters(void *instance, bool value) {
    if (instance != NULL && IsSetMusicFilters) {
        old_SetMusicFilters(instance, false);
        return;
    }
    return old_SetMusicFilters(instance, value);
}
void (*old_UpdateSlideLootbox)(void *instance);
void UpdateSlideLootbox(void *instance) {
    if (instance != NULL) {
        if (IsFastMysteryBoxOpen) {
            *(float *) ((uint64_t) instance + 0x190) = 0;
            *(float *) ((uint64_t) instance + 0x194) = 0;
            *(float *) ((uint64_t) instance + 0x198) = 5;
            *(float *) ((uint64_t) instance + 0x19C) = 0;
            *(float *) ((uint64_t) instance + 0x1A0) = 0;
        }
    }
    return old_UpdateSlideLootbox(instance);
}
bool (*old_IsActiveSetCompletedAndClaimed)(void *instance);
bool IsActiveSetCompletedAndClaimed(void *instance) {
    if (instance != NULL && IsIsActiveSetCompletedAndClaimed) {
          return true;
    }
    return old_IsActiveSetCompletedAndClaimed(instance);
}
bool (*old_IsValidWithAds)(void *instance, int index);
bool IsValidWithAds(void *instance, int index) {
    if (instance != NULL && IsIsValidWithAds) {
          return false;
    }
    return old_IsValidWithAds(instance, index);
}
int (*old_MissionSetValue)(void *instance);
int MissionSetValue(void *instance)
{
if (instance != NULL && MissionSetInput > 0) {
    return (int) MissionSetInput;
    }
    return old_MissionSetValue(instance);
}
void (*old_CamUpdateMenu)(void* player);
void _CamUpdateMenu(void* player) {
    if (player) {
        myCam = player;
    }
    old_CamUpdateMenu(player);
    if (myCam) {
        CamInst = *(void**)((uint64_t)myCam + 0x18);
    }
    if (!CamInst) return;
    void* camTr = get_transform(myCam);
    if (!aspectInitialized) {
        AspectSlider = currentAspect;
        previousAspectSlider = currentAspect;
        aspectInitialized = true;
    }
    if (AspectSlider != previousAspectSlider) {
        SetAspect(CamInst, AspectSlider);
        previousAspectSlider = AspectSlider;
    }
    if (ResetAspectClicked) {
        ResetAspect(CamInst);
        ResetAspectClicked = false;
    }
    if (EnableCamPos && (CameraPosXSlider || CameraPosYSlider || CameraPosZSlider)) {
        if (PlayerGlobalInstance && camTr) {
            Vector3 PlayerLocation = get_position(get_transform(PlayerGlobalInstance));
            set_localPosition(
                camTr,
                Vector3(
                    PlayerLocation.X + CameraPosXSlider,
                    PlayerLocation.Y + CameraPosYSlider,
                    PlayerLocation.Z + CameraPosZSlider
                )
            );
        }
    }
    if (CameraRotation) {
        Quaternion rot = EulerAngles(RCamX, RCamY, RCamZ);
        set_rotation(camTr, rot);
    }
    set_RenderingPath(CamInst, IsDeferredShading ? 3 : -1);
    SetOrthographic(CamInst, orthographic);
    if (orthographic) {
        SetOrthographicSize(CamInst, (orthographicsize + 10.0f) * 4.0f);
        float orthoNear = nearClip + 4.0f - 501.0f;
        float orthoFar  = 1100.0f - farClip;
        if (orthoNear != prevNearClip) {
            SetNearClipPlane(CamInst, orthoNear);
            prevNearClip = orthoNear;
        }
        if (orthoFar != prevFarClip) {
            SetFarClipPlane(CamInst, orthoFar);
            prevFarClip = orthoFar;
        }
    } else {
        float perspNear = nearClip + 4.0f;
        float perspFar  = 1100.0f - farClip;
        if (perspNear != prevNearClip) {
            SetNearClipPlane(CamInst, perspNear);
            prevNearClip = perspNear;
        }
        if (perspFar != prevFarClip) {
            SetFarClipPlane(CamInst, perspFar);
            prevFarClip = perspFar;
        }
    }
    OPT_ENTITY(player);
    if (CameraSpinbotX || CameraSpinbotY || CameraSpinbotZ) {
        if (CameraSpinbotX) RCamX += CameraSpinbotSpeed;
        if (CameraSpinbotY) RCamY += CameraSpinbotSpeed;
        if (CameraSpinbotZ) RCamZ += CameraSpinbotSpeed;
        Quaternion rot = EulerAngles(RCamX, RCamY, RCamZ);
        set_rotation(camTr, rot);
    }
}
void (*old_CamUpdateGameplay)(void* player);
void _CamUpdateGameplay(void* player) {
    if (player) {
        myCam = player;
    }
    old_CamUpdateGameplay(player);
    if (myCam) {
        CamInst = *(void**)((uint64_t)myCam + 0x18);
    }
    void* camTr = get_transform(myCam);
    if (Freecam && camTr) {
        UpdateFreecam(camTr);
        return;
    }
    if (!CamInst) return;
    if (EnableCamPos && (CameraPosXSlider || CameraPosYSlider || CameraPosZSlider)) {
        if (PlayerGlobalInstance && camTr) {
            Vector3 PlayerLocation = get_position(get_transform(PlayerGlobalInstance));
            set_localPosition(
                camTr,
                Vector3(
                    PlayerLocation.X + CameraPosXSlider,
                    PlayerLocation.Y + CameraPosYSlider,
                    PlayerLocation.Z + CameraPosZSlider
                )
            );
        }
    }
    void* CameraEffectsController = *(void **)((uint64_t)myCam + 0x30);
    if (CameraShakeDurationSlider > 0) {
        *(float *) ((uint64_t)player + 0xCC) = CameraShakeDurationSlider;
    }
    if (CameraShakePowerSlider > 0) {
        *(float *) ((uint64_t)player + 0x2C) = CameraShakePowerSlider;
    }
    if (CameraTiltSlider != 0) {
        *(float *) ((uint64_t)player + 0xC8) = CameraTiltSlider;
    }
    if (CameraRotation) {
        Quaternion rot = EulerAngles(RCamX, RCamY, RCamZ);
        set_rotation(camTr, rot);
    }
    if (BHopStrafing) {
        CameraRotation = true;
        BHopStrafe();
    }
    set_RenderingPath(CamInst, IsDeferredShading ? 3 : -1);
    if (SpawnReviveEffect && CameraEffectsController) {
        PlayReviveEffect(CameraEffectsController);
        SpawnReviveEffect = false;
    }
    if (TogglePlaySpeedStripes && CameraEffectsController) {
        Method_PlaySpeedStripes(CameraEffectsController);
        TogglePlaySpeedStripes = false;
    }
    if (ToggleStopSpeedStripes && CameraEffectsController) {
        Method_StopSpeedStripes(CameraEffectsController);
        ToggleStopSpeedStripes = false;
    }
    if (!aspectInitialized) {
        AspectSlider = currentAspect;
        previousAspectSlider = currentAspect;
        aspectInitialized = true;
    }
    if (AspectSlider != previousAspectSlider) {
        SetAspect(CamInst, AspectSlider);
        previousAspectSlider = AspectSlider;
    }
    if (ResetAspectClicked) {
        ResetAspect(CamInst);
        ResetAspectClicked = false;
    }
    SetOrthographic(CamInst, orthographic);
    if (orthographic) {
        SetOrthographicSize(CamInst, (orthographicsize + 10.0f) * 4.0f);
        float orthoNear = nearClip + 4.0f - 501.0f;
        float orthoFar  = 1100.0f - farClip;
        if (orthoNear != prevNearClip) {
            SetNearClipPlane(CamInst, orthoNear);
            prevNearClip = orthoNear;
        }
        if (orthoFar != prevFarClip) {
            SetFarClipPlane(CamInst, orthoFar);
            prevFarClip = orthoFar;
        }
    } else {
        float perspNear = nearClip + 4.0f;
        float perspFar  = 1100.0f - farClip;
        if (perspNear != prevNearClip) {
            SetNearClipPlane(CamInst, perspNear);
            prevNearClip = perspNear;
        }
        if (perspFar != prevFarClip) {
            SetFarClipPlane(CamInst, perspFar);
            prevFarClip = perspFar;
        }
    }
    if (PlayerGlobalInstance && firstPerson) {
        Vector3 PlayerLocation = get_position(get_transform(PlayerGlobalInstance));
        set_localPosition(
            camTr,
            Vector3(PlayerLocation.X, PlayerLocation.Y + 10.0f, PlayerLocation.Z - 180.0f)
        );
    }
    if (CameraSpinbotX || CameraSpinbotY || CameraSpinbotZ) {
        if (CameraSpinbotX) RCamX += CameraSpinbotSpeed;
        if (CameraSpinbotY) RCamY += CameraSpinbotSpeed;
        if (CameraSpinbotZ) RCamZ += CameraSpinbotSpeed;
        Quaternion rot = EulerAngles(RCamX, RCamY, RCamZ);
        set_rotation(camTr, rot);
    }
    OPT_ENTITY(player);
}
void (*old_BackgroundUpdate)(void *instance) = nullptr;
void BackgroundUpdate(void *instance) {
    if (instance != nullptr) {
        void *DepthMaterial = *(void**)((uint64_t)instance + 0x20);
        if (BackgroundDistanceSlider) {
            *(float*)((uint64_t)instance + 0x38) = BackgroundDistanceSlider;
        }
        if (DepthMaterial != nullptr) {
            if (SkyBoxColor) {
                if (set_Skybox != nullptr) {
                    set_Skybox(DepthMaterial);
                }
                if (set_Color != nullptr) {
                    set_Color(DepthMaterial, SkyColor);
                    UpdateSkyRainbowColor();
                }
            }
        }
    }
    if (old_BackgroundUpdate != nullptr) {
        old_BackgroundUpdate(instance);
    }
}
void (*old_PlaySpeedStripes)(void *instance);
void PlaySpeedStripes(void *instance) {
    if (instance != NULL && IsPlaySpeedStripes) {
            return;
    }
    old_PlaySpeedStripes(instance);
}
void (*old_StopSpeedStripes)(void *instance);
void StopSpeedStripes(void *instance) {
    if (instance != NULL && IsStopSpeedStripes) {
            return;
    }
    old_StopSpeedStripes(instance);
}
bool (*old_ApplyFollow)(void* instance, void* context);
bool ApplyFollow(void* instance, void* context) {
    if (instance && IsApplyFollow) {
        return true;
    }
    return old_ApplyFollow(instance, context);
}
bool (*old_ApplyStop)(void* instance, void* context);
bool ApplyStop(void* instance, void* context) {
    if (instance != NULL && IsApplyStop) {
          return false;
    }
    return old_ApplyStop(instance, context);
}
void (*old_OnReset)(void *instance);
void OnReset(void *instance) {
    if (instance != NULL && IsOnReset) {
            return;
    }
    old_OnReset(instance);
}
void (*old_OnCharacterImpact)(void* instance, void* obj);
void OnCharacterImpact(void* instance, void* obj) {
    if (instance && IsOnCharacterImpact) {
        return;
    }
    old_OnCharacterImpact(instance, obj);
}
void (*old_ShowDizzyStars)(void *instance);
void ShowDizzyStars(void *instance ) {
    if (instance != NULL && IsShowDizzyStars) {
            return;
    }
    old_ShowDizzyStars(instance);
}
void (*old_ShowHoverboardCrashEffect)(void *instance);
void ShowHoverboardCrashEffect(void *instance ) {
    if (instance != NULL && IsShowHoverboardCrashEffect) {
            return;
    }
    old_ShowHoverboardCrashEffect(instance);
}
void (*old_ShowRollDirt)(void *instance);
void ShowRollDirt(void *instance ) {
    if (instance != NULL && IsShowRollDirt) {
            return;
    }
    old_ShowRollDirt(instance);
}
void (*old_ShowBushLeaves)(void *instance);
void ShowBushLeaves(void *instance ) {
    if (instance != NULL && IsShowBushLeaves) {
            return;
    }
    old_ShowBushLeaves(instance);
}
void (*old_ShowGrind)(void *instance);
void ShowGrind(void *instance ) {
    if (instance != NULL && IsShowGrind) {
            return;
    }
    return old_ShowGrind(instance);
}
void (*old_ShowFlightPuffEffect)(void* instance, int mode);
void ShowFlightPuffEffect(void* instance, int mode) {
    if (instance && IsShowFlightPuffEffect) {
        return;
    }
    old_ShowFlightPuffEffect(instance, mode);
}
void (*old_ShowPogostickEffects)(void* instance, bool show, void* pogostgostickAttachPoints);
void ShowPogostickEffects(void* instance, bool show, void* pogostickAttachPoints) {
    if (instance && IsShowPogostickEffects) {
        return;
    }
    old_ShowPogostickEffects(instance, show, pogostickAttachPoints);
}
void (*old_ShowScoreBoosterEffects)(void *instance);
void ShowScoreBoosterEffects(void *instance ) {
    if (instance != NULL && IsShowScoreBoosterEffects) {
            return;
    }
    return old_ShowScoreBoosterEffects(instance);
}
void (*old_ShowReviveEffect)(void *instance);
void ShowReviveEffect(void *instance ) {
    if (instance != NULL && IsShowReviveEffect) {
            return;
    }
    return old_ShowReviveEffect(instance);
}
void (*old_ShowSprayCan)(void* instance, bool show, void* prefab, int attachPoint);
void ShowSprayCan(void* instance, bool show, void* prefab, int attachPoint) {
    if (instance) {
        return;
    }
    old_ShowSprayCan(instance, show, prefab, attachPoint);
}
void (*old_OnEnablePickupAnimation)(void *instance);
void OnEnablePickupAnimation(void *instance ) {
    if (instance != NULL && IsOnEnablePickupAnimation) {
            return;
    }
    return old_OnEnablePickupAnimation(instance);
}
void (*old_UpdateEffects)(void *instance);
void UpdateEffects(void *instance) {
    if (instance != NULL) {
        void* ThemeConfig = *(void **)((uint64_t)instance + 0xD0);
        if (!ThemeConfig) return;
        void* RollDirtEffectController = *(void **)((uint64_t)instance + 0xC0);
        if (!RollDirtEffectController) return;
        void* BushCollisionEffectController = *(void **)((uint64_t)instance + 0xB8);
        if (!BushCollisionEffectController) return;
        void* _rockEffect = *(void **)((uint64_t)RollDirtEffectController + 0x18);
        void* _dustEffect = *(void **)((uint64_t)RollDirtEffectController + 0x20);
        void* _leavesEffect = *(void **)((uint64_t)BushCollisionEffectController + 0x18);
        if (_dustEffect) {
            if (RollDustSize != prevRollDustSize) {
                set_startSize(_dustEffect, RollDustSize);
                prevRollDustSize = RollDustSize;
            }
        }
        if (_rockEffect) {
            if (RollRockSize != prevRollRockSize) {
                set_startSize(_rockEffect, RollRockSize);
                prevRollRockSize = RollRockSize;
            }
        }
        if (_leavesEffect) {
            if (LeavesSize != prevLeavesSize) {
                set_startSize(_leavesEffect, LeavesSize);
                prevLeavesSize = LeavesSize;
            }
        }
        if (_dustEffect && ChangeDustColor) {
            UpdateDustRainbowColor();
            Color DustColor = SetColorDust;
            set_startColor(_dustEffect, DustColor);
        }
    }
    old_UpdateEffects(instance);
}
void (*old_HideDizzyStars)(void *instance);
void HideDizzyStars(void *instance ) {
    if (instance != NULL && (IsHideDizzyStars && IsHideAll)) {
            return;
    }
    return old_HideDizzyStars(instance);
}
void (*old_HideBushLeaves)(void *instance);
void HideBushLeaves(void *instance ) {
    if (instance != NULL && (IsHideBushLeaves && IsHideAll)) {
            return;
    }
    return old_HideBushLeaves(instance);
}
void (*old_HideRollDirt)(void *instance);
void HideRollDirt(void *instance ) {
    if (instance != NULL && (IsHideRollDirt && IsHideAll)) {
            return;
    }
    return old_HideRollDirt(instance);
}
void (*old_HideGrind)(void *instance);
void HideGrind(void *instance ) {
    if (instance != NULL && (IsHideGrind && IsHideAll)) {
            return;
    }
    return old_HideGrind(instance);
}
void (*old_fov)(void *instance, float value);
void new_fov(void *instance, float value) {
    if (instance != NULL) {
        if (fovvalue > 1) {
            old_fov(instance, fovvalue);
            return;
        }
    }
    old_fov(instance, value);
}
void (*old_timescale)(float value);
void new_timescale(float value) {
    if(timescalevalue != 0 && timescalevalue != 999) {
        old_timescale(timescalevalue);
        return;
    }
    old_timescale(value);
}
void (*old_audiospeed)(void *instance, float value);
void new_audiospeed(void *instance, float value) {
    if (instance != NULL) {
        if ((timescaleaudio > 0 || timescaleaudio != 1) && ChangeAudioSpeed) {
            old_audiospeed(instance, timescaleaudio);
            return;
        }
    }
    old_audiospeed(instance, value);
}
void (*old_PlayMusic)(void *instance);
void PlayMusic(void *instance) {
    if (instance && !MusicSource) {
        void *audioSource = *(void **)((uint64_t)instance + 0x18);
        if (audioSource) {
            MusicSource = audioSource;
        }
    }
    old_PlayMusic(instance);
}
void (*old_Update_CharacterAudio)(void *instance);
void Update_CharacterAudio(void *instance ) {
    if (instance != NULL) {
        void* _jetpackSource = *(void **)((uint64_t)instance + 0x108);
        void* _magnetSource = *(void **)((uint64_t)instance + 0x110);
        void* _reviveSource = *(void **)((uint64_t)instance + 0x118);
        if (_jetpackSource && CharacterAudioSource1 != _jetpackSource)
        CharacterAudioSource1 = _jetpackSource;
        if (_magnetSource && CharacterAudioSource2 != _magnetSource)
            CharacterAudioSource2 = _magnetSource;
        if (_reviveSource && CharacterAudioSource3 != _reviveSource)
            CharacterAudioSource3 = _reviveSource;
    }
    old_Update_CharacterAudio(instance);
}
void (*old_PickUpHitPickups)(void *instance);
void PickUpHitPickups(void *instance ) {
    if (instance != NULL && IsPickUpHitPickups) {
            return;
    }
    old_PickUpHitPickups(instance);
}
void (*old_OnPickedUp)(void *instance);
void OnPickedUp(void *instance ) {
    if (instance != NULL && IsOnPickedUp) {
            return;
    }
    old_OnPickedUp(instance);
}
void (*old_PickUp)(void *instance, void *motor);
void PickUp(void *instance, void *motor) {
    if (instance != NULL && IsPickUp) {
            return;
    }
    old_PickUp(instance, motor);
}
void (*old_PickUpPogostick)(void *instance, void *motor);
void PickUpPogostick(void *instance, void *motor) {
    if (instance != NULL && IsPickUpPogostick) {
        return;
    }
    old_PickUpPogostick(instance, motor);
}
void OnRunStart() {
    if (SetSeedsInput == 0) {
        CurrentSeed = 0;
        SeedLockedThisRun = false;
    }
    lastSetSeedsInput = SetSeedsInput;
    prepareRouteNextMap = false;
    if (MacrobotRecordingMode || MacrobotPlaybackMode) {
        MacroBotFrameCounter = 0;
        MacroBotPlaybackInputIdx = 0;
        MacroBotPlaybackSnapIdx = 0;
        MacroBotDriftAmount = 0.0f;
    }
}
void (*orig_StartRun)(void *instance);
void hooked_StartRun(void *instance) {
    if (instance != NULL) {
        OnRunStart();
        goldenActivated = false;
    }
    orig_StartRun(instance); 
}
int (*old_PowerupLevelValue)(void *instance);
int PowerupLevelValue(void *instance) {
    if (instance != NULL && PowerupLevelSlider > 0) {
            return PowerupLevelSlider;
         }
            return old_PowerupLevelValue(instance);
}
void (*_UpdatePower)(void *instance);
void UpdatePower(void *instance) {
    if (instance != NULL) {
        if (UnlimitedPowerup) {
            *(float *) ((uint64_t) instance + 0x20) = 1.0f;
        }
        if (NoHoverboardCooldown) {
            *(float *) ((uint64_t) instance + 0x24) = 2000.0f;
        }       
    }
    _UpdatePower(instance);
}
bool (*old_get_ShouldHideIndicator)(void *instance);
bool get_ShouldHideIndicator(void *instance) {
    if (instance != NULL && Isget_ShouldHideIndicator) {
          return true;
    }
    return old_get_ShouldHideIndicator(instance);
}
bool (*old_get_WithinHeadstartTimer)(void *instance);
bool get_WithinHeadstartTimer(void *instance) {
    if (instance != NULL && Isget_WithinHeadstartTimer) {
          return false;
    }
    return old_get_WithinHeadstartTimer(instance);
}
bool (*old_get_WithinBoosterTimer)(void *instance);
bool get_WithinBoosterTimer(void *instance) {
    if (instance != NULL && Isget_WithinBoosterTimer) {
          return false;
    }
    return old_get_WithinBoosterTimer(instance);
}
bool (*old_get_CanUseBooster)(void *instance);
bool get_CanUseBooster(void *instance) {
    if (instance != NULL && Isget_CanUseBooster) {
          return false;
    }
    return old_get_CanUseBooster(instance);
}
void (*old_ShowHoverboard)(void *instance, bool randomBoard);
void ShowHoverboard(void *instance, bool randomBoard) {
    if (instance != NULL && IsShowHoverboard) {
        return;
    }
    old_ShowHoverboard(instance, randomBoard);
}
void (*old_ShowHoverboardV2)(void *instance, void *hoverboard, bool randomBoard);
void ShowHoverboardV2(void *instance, void *hoverboard, bool randomBoard) {
    if (instance != NULL && IsShowHoverboardV2) {
        return;
    }
    old_ShowHoverboardV2(instance, hoverboard, randomBoard);
}
void (*old_TryToActivateHoverboard)(void *instance);
void TryToActivateHoverboard(void *instance ) {
    if (instance != NULL && IsTryToActivateHoverboard) {
            return;
    }
    if (MacrobotPlaybackMode) return;
    if (MacrobotRecordingMode) RecordMacroBotInput(4);
    old_TryToActivateHoverboard(instance);
}
void (*old_ShowSneakers)(void *instance, bool show);
void ShowSneakers(void *instance, bool show) {
    if (instance != NULL && (IsShowSneakers || IsShowSneakersV2)) {
        return;
    }
    old_ShowSneakers(instance, show);
}
void (*old_SetSuperSneakersState)(void *instance, bool hasSneakers);
void SetSuperSneakersState(void *instance, bool hasSneakers) {
    if (instance != NULL && (IsShowSneakersV2 || IsSneakersAnimations)) {
            return;
    }
    old_SetSuperSneakersState(instance, hasSneakers);
}
void (*old_FinishFlight)(void *instance);
void FinishFlight(void *instance ) {
    if (instance != NULL && IsFinishFlight) {
            return;
    }
    old_FinishFlight(instance);
}
void(*old_ShowFlight)(void *instance, bool show, int flightMode);
void ShowFlight(void *instance, bool show, int flightMode) {
    if (instance != NULL && IsShowFlight) return;
    old_ShowFlight(instance, show, flightMode);
}
void(*old_SetFlightState)(void *instance, bool enabled, int flightMode);
void SetFlightState(void *instance, bool enabled, int flightMode) {
    if (instance != NULL && IsSetFlightState) return;
    old_SetFlightState(instance, enabled, flightMode);
}
void (*old_ShowPogostick)(void *instance, bool show);
void ShowPogostick(void *instance, bool show) {
    if (instance != NULL && IsShowPogostick) {
        return;
    }
    old_ShowPogostick(instance, show);
}
void (*old_ShowMagnet)(void *instance, bool show);
void ShowMagnet(void *instance, bool show) {
    if (instance != NULL && IsShowMagnet) {
        return;
    }
    old_ShowMagnet(instance, show);
}
void(*old_SetPogostickState)(void *instance, bool hasPogostick);
void SetPogostickState(void *instance, bool hasPogostick) {
    if (instance != NULL && IsSetPogostickState) {
        return;
    }
    old_SetPogostickState(instance, hasPogostick);
}
void(*old_SetMagnetState)(void *instance, bool hasMagnet);
void SetMagnetState(void *instance, bool hasMagnet) {
    if (instance != NULL && IsSetMagnetState) {
        return;
    }
    old_SetMagnetState(instance, hasMagnet);
}
void(*old_StartMagnetizer)(void *instance, void *goalTransform, void *characterCenter, float speed, bool isSneakersMagnet, void *onCompleted);
void StartMagnetizer(void *instance, void *goalTransform, void *characterCenter, float speed, bool isSneakersMagnet, void *onCompleted) {
    if (instance != NULL && IsStartMagnetizer) return;
    old_StartMagnetizer(instance, goalTransform, characterCenter, speed, isSneakersMagnet, onCompleted);
}
void (*old_JetpackUpdate)(void *_player);
void _JetpackUpdate(void *_player) {
    if(_player != NULL) {
    void* jetpackCoinSpawner = *(void **)((uint64_t)_player + 0x20);
    if (JetpackTargetHeight) {
        *(float *) ((uint64_t) _player + 0x38) = JetpackTargetHeight;
        }
    if (JetpackHeightAdjustmentTime) {
        *(float *) ((uint64_t) _player + 0x40) = JetpackHeightAdjustmentTime;
        }
    if (JetpackCoinZStartPosition) {
        *(float *) ((uint64_t) _player + 0x44) = JetpackCoinZStartPosition;
        }
    if (JetpackCoinYPosition) {
        *(float *) ((uint64_t) jetpackCoinSpawner + 0x40) = JetpackCoinYPosition;
        }
    if (JetpackDistanceBetweenCoins) {
        *(float *) ((uint64_t) jetpackCoinSpawner + 0x44) = JetpackDistanceBetweenCoins;
        }
    if (JetpackCoinsBetweenPathNodes) {
        *(int *) ((uint64_t) jetpackCoinSpawner + 0x48) = JetpackCoinsBetweenPathNodes;
        }
    }
    old_JetpackUpdate(_player);
}
void (*old_PogostickUpdate)(void *_player);
void _PogostickUpdate(void *_player) {
    if(_player != NULL) {
        void* pogostickPickupConfig = *(void **)((uint64_t)_player + 0x40);
        void* pogostickCoinSpawner = *(void **)((uint64_t)_player + 0x20 + 0x1C);
        if (PogoStickJumpHeightSlider) {
        *(float *) ((uint64_t) pogostickPickupConfig + 0x18) = PogoStickJumpHeightSlider;
        }
        if (PogoStickJumpDistanceSlider) {
        *(float *) ((uint64_t) pogostickPickupConfig + 0x1C) = PogoStickJumpDistanceSlider;
        }
        if (PogoStickJumpApexTime) {
        *(float *) ((uint64_t) pogostickPickupConfig + 0x28) = PogoStickJumpApexTime;
        }
        if (PogoStickCoinsRows) {
        *(int *) ((uint64_t) _player + 0x54) = PogoStickCoinsRows;
        }
        if (PogoStickZStart) {
        *(float *) ((uint64_t) _player + 0x4C) = PogoStickZStart;
        }
        if (PogoStickZEnd) {
        *(float *) ((uint64_t) _player + 0x50) = PogoStickZEnd;
        }
        if (PogoStickYOffset) {
        *(float *) ((uint64_t) _player + 0x48) = PogoStickYOffset;
        }
    }
    old_PogostickUpdate(_player);
}
void (*old_OnTeleportEffectActivated)(void *instance);
void OnTeleportEffectActivated(void *instance ) {
    if (instance != NULL && IsOnTeleportEffectActivated) {
            return;
    }
    old_OnTeleportEffectActivated(instance);
}
void (*old_OnGliderEffectActivated)(void *instance);
void OnGliderEffectActivated(void *instance ) {
    if (instance != NULL && IsOnGliderEffectActivated) {
            return;
    }
    return old_OnGliderEffectActivated(instance);
}
void (*old_OnLowriderEffectActivated)(void *instance);
void OnLowriderEffectActivated(void *instance ) {
    if (instance != NULL && IsOnLowriderEffectActivated) {
            return;
    }
    return old_OnLowriderEffectActivated(instance);
}
void (*old_OnSpeedupEffectActivated)(void *instance);
void OnSpeedupEffectActivated(void *instance ) {
    if (instance != NULL && IsOnSpeedupEffectActivated) {
            return;
    }
    return old_OnSpeedupEffectActivated(instance);
}
void*(*old_AnimateButtonGlow)(void *instance, void *glowSprite);
void* AnimateButtonGlow(void *instance, void *glowSprite) {
    if (instance != NULL && IsAnimateButtonGlow) return NULL;
    return old_AnimateButtonGlow(instance, glowSprite);
}
void (*old_HandleMagnetPickedUp)(void *instance);
void HandleMagnetPickedUp(void *instance ) {
    if (instance != NULL && IsHandleMagnetPickedUp) {
            return;
    }
    return old_HandleMagnetPickedUp(instance);
}
void (*old_HandleJetpackPickedUp)(void *instance);
void HandleJetpackPickedUp(void *instance ) {
    if (instance != NULL && IsHandleJetpackPickedUp) {
            return;
    }
    return old_HandleJetpackPickedUp(instance);
}
void (*old_HandleSuperSneakersPickedUp)(void *instance);
void HandleSuperSneakersPickedUp(void *instance ) {
    if (instance != NULL && IsHandleSuperSneakersPickedUp) {
            return;
    }
    return old_HandleSuperSneakersPickedUp(instance);
}
void (*old_HandleDoubleScorePickedUp)(void *instance);
void HandleDoubleScorePickedUp(void *instance ) {
    if (instance != NULL && IsHandleDoubleScorePickedUp) {
            return;
    }
    return old_HandleDoubleScorePickedUp(instance);
}
void (*old_HandleMysteryPowerupPickedUp)(void *instance);
void HandleMysteryPowerupPickedUp(void *instance ) {
    if (instance != NULL && IsHandleMysteryPowerupPickedUp) {
            return;
    }
    return old_HandleMysteryPowerupPickedUp(instance);
}
void (*old_HandlePogostickPickedUp)(void *instance);
void HandlePogostickPickedUp(void *instance ) {
    if (instance != NULL && IsHandlePogostickPickedUp) {
            return;
    }
    return old_HandlePogostickPickedUp(instance);
}
void (*old_SpawnLoadedHoverboard)(void *instance);
void SpawnLoadedHoverboard(void *instance ) {
    if (instance != NULL && IsSpawnLoadedHoverboard) {
            return;
    }
    old_SpawnLoadedHoverboard(instance);
}
void (*old_ItemUpdate)(void *instance);
void ItemUpdate(void *instance) {
    if (instance != NULL) {
          if (Magnet) {
      MagnetPickedup(instance, 1);
          }
          if (Jetpack) {
      JetpackPickedup(instance, 1);
          }
          if (Sneakers) {
      SneakersPickedup(instance, 1);
          }
          if (DoubleScore) {
      DoubleScorePickedup(instance, 1);
          }
          if (Hoverboard) {
      HoverboardPickedup(instance, 1);
          }
          if (Pogostick) {
      PogostickPickedup(instance, 1);
          }
          if (MysteryPowerup) {
      MysteryPowerupPickedup(instance, 1);
          }
    }
    return old_ItemUpdate(instance);
}
void(*old_SpawnCoin)(void *instance, float track, float zPos, void *parent);
void SpawnCoin(void *instance, float track, float zPos, void *parent) {
    if (instance != NULL && IsSpawnCoin) {
        return;
    }
    old_SpawnCoin(instance, track, zPos, parent);
}
void (*old_Update_GuardAndDogBehaviour)(void *instance);
void Update_GuardAndDogBehaviour(void *instance) {
    if (instance != NULL) {
        if (IsUpdate_GuardAndDogBehaviour) {
            return;
        }
        void* policeTr = get_transform(instance);
        if(isLocalPoliceSizeX || isLocalPoliceSizeY || isLocalPoliceSizeZ) { 
            set_localScale(policeTr, Vector4(isLocalPoliceSizeX, isLocalPoliceSizeY, isLocalPoliceSizeZ));
        }
        static bool wasCatchupActive = false;
        bool isCatchupActive = (PlayAsPoliceman || ChasePoliceman);
        if (isCatchupActive)
        {
            DoCatchup(instance, 0.7f);
            wasCatchupActive = true;
        }
        else
        {
            if (wasCatchupActive)
            {
                DoCatchupDecayTween(instance);  
                wasCatchupActive = false;
            }
        }
        if (PlayAsPoliceman) {
            *(float *) ((uint64_t) instance + 0x18) = 0.0f;
        } else if (ChasePoliceman) {
            *(float *) ((uint64_t) instance + 0x18) = -20.0f;
        } else {
            *(float *) ((uint64_t) instance + 0x18) = 10.0f;
        }
        if (IsHandleOnCharacterStumbleRecovered || ChasePoliceman || PlayAsPoliceman) {
            *(float *) ((uint64_t) instance + 0x24) = INFINITY;
        }
        if (IsSpinbotPoliceX || IsSpinbotPoliceY || IsSpinbotPoliceZ) {
            RotateXYZ(policeTr, IsSpinbotPoliceX ? isPoliceSpinbotSpeedValueX : 0.0f, IsSpinbotPoliceY ? isPoliceSpinbotSpeedValueY : 0.0f, IsSpinbotPoliceZ ? isPoliceSpinbotSpeedValueZ : 0.0f);
        }
        if (IsSpinbotPoliceCrazy){
            RotateXYZ(policeTr, 50.0f, 180.0f, 360.0f);
        }
        if (PoliceRotation) {
            Vector3 PRotation = Vector3(RPoliceY, RPoliceZ, RPoliceX);
            Quaternion PlayerRotation = EulerAngles(PRotation.X, PRotation.Y, PRotation.Z);
            set_rotation(policeTr, PlayerRotation);
        }
        void* _guardAndDogGraphics = *(void **)((uint64_t)instance + 0x60);
        void* _guardAnimator = *(void **)((uint64_t)_guardAndDogGraphics + 0x18);
        void* _dogAnimator = *(void **)((uint64_t)_guardAndDogGraphics + 0x20);
        if (_guardAnimator && (AnimationSpeedValuePolice != previousAnimationSpeedPolice)) {
            SetAnimationSpeed(_guardAnimator, AnimationSpeedValuePolice);
            previousAnimationSpeedPolice = AnimationSpeedValuePolice;
        }
        if (_dogAnimator && (AnimationSpeedValueDog != previousAnimationSpeedDog)) {
            SetAnimationSpeed(_dogAnimator, AnimationSpeedValueDog);
            previousAnimationSpeedDog = AnimationSpeedValueDog;
        }
    }
    old_Update_GuardAndDogBehaviour(instance);
}
float (*old_get_ReactionDelay)(void *instance);
float get_ReactionDelay(void *instance) {
    if (instance != NULL && (PlayAsPoliceman || ZeroReactionDelay)) {
          return 0.0;
    }
    return old_get_ReactionDelay(instance);
}
bool (*old_Jump)(void *instance);
bool new_Jump(void *instance) {
    if (instance != NULL && IsJump) {
          return false;
    }
    return old_Jump(instance);
}
bool (*old_Dive)(void *instance);
bool new_Dive(void *instance) {
    if (instance != NULL && IsDive) {
          return false;
    }
    return old_Dive(instance);
}
bool(*old_ChangeLane)(void *instance, int laneOffset);
bool new_ChangeLane(void *instance, int laneOffset) {
    if (instance != NULL && IsChangeLane) {
        return false;
    }
    return old_ChangeLane(instance, laneOffset);
}
void (*old_SpawnEntities)(void *instance);
void new_SpawnEntities(void *instance) {
    if (instance != NULL && IsRemoveAllPowerupsAndCoins) {
        return;
    }
    old_SpawnEntities(instance);
}
bool (*old_Despawn)(void *instance);
bool new_Despawn(void *instance) {
    if (instance != NULL && NoPickupDespawn) {
        return false;
    }
    return old_Despawn(instance);
}
void (*old_PickupRotator_Update)(void *instance);
void PickupRotator_Update(void *instance) {
    if (instance != NULL) {
        if(isLocalPickupSizeX || isLocalPickupSizeY || isLocalPickupSizeZ){ 
            set_localScale(get_transform(instance), Vector4(isLocalPickupSizeX, isLocalPickupSizeY, isLocalPickupSizeZ));
        }
        if (NoPickupRotation) {
            *(float *)((uint64_t)instance + 0x18) = 0.0f;
        } else {
            *(float *)((uint64_t)instance + 0x18) = 180.0f;
        }
        if (PickupRotationSpeed != 0) {
            *(float *)((uint64_t)instance + 0x18) = PickupRotationSpeed;
        }
        if (PickupRotationOffset != 0) {
            *(float *)((uint64_t)instance + 0x1C) = PickupRotationOffset;
        }
    }
    return old_PickupRotator_Update(instance);
}
bool (*old_IsDoneInitializing)(void *instance);
bool new_IsDoneInitializing(void *instance) {
    if (instance != NULL && InvisibleTrack) {
        return false;
    }
    return old_IsDoneInitializing(instance);
}
void (*old_GetConstraint)(void *instance, int side);
void new_GetConstraint(void *instance, int side) {
    if (instance != NULL && RemoveCityModels) {
        return;
    }
    old_GetConstraint(instance, side);
}
void(*old_BeginChunkPlacement)(void *instance, void *chunkPrefab);
void BeginChunkPlacement(void *instance, void *chunkPrefab) {
    if (instance != NULL && DestroyTheMap) {
        return;
    }
    old_BeginChunkPlacement(instance, chunkPrefab);
}
float (*old_get_SpeedModifier)(void *instance);
float new_get_SpeedModifier(void *instance)
{ 
if (instance != NULL && CoinLengthSlider > 0) {
    return (float) CoinLengthSlider;
    }
    return old_get_SpeedModifier(instance);
}
void (*old_MovingTrain_Update)(void *instance);
void MovingTrain_Update(void *instance) {
    if (instance != NULL) {
        void* trainTr = get_transform(instance);
        if(isLocalTrainSizeX || isLocalTrainSizeY || isLocalTrainSizeZ){ 
            set_localScale(trainTr, Vector4(isLocalTrainSizeX, isLocalTrainSizeY, isLocalTrainSizeZ));
        }
        if (TrainSpeedSlider) {
            *(float *) ((uint64_t) instance + 0xB0) = TrainSpeedSlider;
        }
        if (StopMovingTrain) {
            *(float *) ((uint64_t) instance + 0xB0) = 0.0f;
        }
        if (AllowTrainRotation) {
            Vector3 PRotation = Vector3(RTrainY, RTrainZ, RTrainX);
            Quaternion PlayerRotation = EulerAngles(PRotation.X, PRotation.Y, PRotation.Z);
            set_rotation(trainTr, PlayerRotation);
        }
        if(IsSpinbotTrainX) {
        RotateXYZ(trainTr, SpinbotTrainX, 0, 0);
        }
        if(IsSpinbotTrainY) {
        RotateXYZ(trainTr, 0, SpinbotTrainY, 0);
        }
        if(IsSpinbotTrainZ) {
        RotateXYZ(trainTr, 0, 0, SpinbotTrainZ);
        }
        if(IsSpinbotTrainCrazy) {
        RotateXYZ(trainTr, 50.0f, 180.0f, 360.0f);
        }       
    }
    old_MovingTrain_Update(instance);
}
void (*orig_CheckSwipeDir)(void* instance, int swipeDir);
void hook_CheckSwipeDir(void* instance, int swipeDir) {
    if (MacrobotPlaybackMode) return;
    if (instance != NULL) {
        if (ChaosMirrorControls) {
            if (swipeDir == 3) swipeDir = 4;
            else if (swipeDir == 4) swipeDir = 3;
            else if (swipeDir == 1) swipeDir = 2;
            else if (swipeDir == 2) swipeDir = 1;
        }
        if (MacrobotRecordingMode) {
            uint8_t action = 255;
            switch (swipeDir) {
                case 1: action = 0; break;
                case 2: action = 1; break;
                case 3: action = 2; break;
                case 4: action = 3; break;
                case 7: action = 4; break;
            }
            if (action != 255) RecordMacroBotInput(action);
        }
    }    
    orig_CheckSwipeDir(instance, swipeDir);
}
void (*old_Update_EndRunSlice)(void *instance);
void Update_EndRunSlice(void *instance) {
    if (instance) {
        EndRunSlice = instance;
    } else {
        EndRunSlice = nullptr;
    }
    old_Update_EndRunSlice(instance);
}
std::unordered_map<void*, bool> shadowAppliedState;
void (*old_Update_ShadowEffectController)(void *instance);
void Update_ShadowEffectController(void *instance)
{
    if (!instance)
    {
        old_Update_ShadowEffectController(instance);
        return;
    }
    old_Update_ShadowEffectController(instance);
    bool wantedState = !IsNoShadow;
    if (!shadowAppliedState.count(instance))
    {
        shadowAppliedState[instance] = !wantedState; 
    }
    if (shadowAppliedState[instance] != wantedState)
    {
        ToggleShadow(instance);
        shadowAppliedState[instance] = wantedState;
    }
}
void (*old_Update_AgeSelectionSlider)(void *instance);
void Update_AgeSelectionSlider(void *instance) {
    if (instance) {
        AgeSelectionInstance = instance;
    }
    old_Update_AgeSelectionSlider(instance);
}
void (*old_Update_AgeGateHandler)(void *instance);
void Update_AgeGateHandler(void *instance) {
    if (instance) {
        AgeGateHandler = instance;
    }
    old_Update_AgeGateHandler(instance);
}
void (*old_Update_DataHandlingHandler)(void *instance);
void Update_DataHandlingHandler(void *instance) {
    if (instance) {
        DataHandlingHandler = instance;
    }
    old_Update_DataHandlingHandler(instance);
}
void (*old_Update_DataConsentHandler)(void *instance);
void Update_DataConsentHandler(void *instance) {
    if (instance) {
        DataConsentHandler = instance;
    }
    old_Update_DataConsentHandler(instance);
}
void (*old_Update_PauseSlice)(void *instance);
void Update_PauseSlice(void *instance) {
    if (instance) {
        void *missionStatusOverview = *(void**)((uint64_t)instance + 0x110);
        if (missionStatusOverview) {
            PauseSlice = instance;
        } else {
            PauseSlice = NULL;
        }
    } else {
        PauseSlice = NULL;
    }
    old_Update_PauseSlice(instance);
}
void (*old_Update_RunStateCountdown)(void *instance);
void Update_RunStateCountdown(void *instance) {
    if (instance) {
        RunStateCountdown = instance;
    } else {
        RunStateCountdown = NULL;
    }
    old_Update_RunStateCountdown(instance);
}
void (*old_Update_CameraRigController)(void *instance);
void Update_CameraRigController(void *instance) {
    if (instance) {
        CameraRigController = instance;
    }
    old_Update_CameraRigController(instance);
}

void* hack_thread(void*) {
    while (!isLibraryLoaded(targetLibName)) {
        sleep(1);
    }
        setShader("_OFF");
        LogShaders();
        Wallhack();
        #if defined(__aarch64__)
        dobby_enable_near_branch_trampoline();
        HOOK_LIB("libil2cpp.so", "0xF74E1C", get_CanJump, old_get_CanJump);
        HOOK_LIB("libil2cpp.so", "0xD360B8", Stumble, old_Stumble);
        HOOK_LIB("libil2cpp.so", "0xF786A8", ApplyGravity, old_ApplyGravity);
        HOOK_LIB("libil2cpp.so", "0xF77EF8", CancelLaneChanging, old_CancelLaneChanging);
        HOOK_LIB("libil2cpp.so", "0xF6A5BC", Update_CharacterGraphics, old_Update_CharacterGraphics);
        HOOK_LIB("libil2cpp.so", "0xF6E6AC", OnLand, old_OnLand);
        HOOK_LIB("libil2cpp.so", "0xF6EA58", OnDive, old_OnDive);
        HOOK_LIB("libil2cpp.so", "0xF6EB30", OnRoll, old_OnRoll);
        HOOK_LIB("libil2cpp.so", "0xF6DF20", SetRunSpeed, old_SetRunSpeed);
        HOOK_LIB("libil2cpp.so", "0xF6E190", OnLaneChanged, old_OnLaneChanged);
        HOOK_LIB("libil2cpp.so", "0xF6E2DC", OnJump, old_OnJump);
        HOOK_LIB("libil2cpp.so", "0xF6E454", OnDoubleJump, old_OnDoubleJump);
        HOOK_LIB("libil2cpp.so", "0xF6E568", OnFallStarted, old_OnFallStarted);
        HOOK_LIB("libil2cpp.so", "0xF6E040", HandleRollingEnded, old_HandleRollingEnded);
        HOOK_LIB("libil2cpp.so", "0xBCC6B8", GetRandomAnimation, old_GetRandomAnimation);
        HOOK_LIB("libil2cpp.so", "0xD351B0", OnLaneChangeStarted, old_OnLaneChangeStarted);
        HOOK_LIB("libil2cpp.so", "0xF6E088", OnStartRunTransition, old_OnStartRunTransition);
        HOOK_LIB("libil2cpp.so", "0xBCB460", ApplyOverride, old_ApplyOverride);
        HOOK_LIB("libil2cpp.so", "0xF76098", get_LaneChangeDuration, old_get_LaneChangeDuration);
        HOOK_LIB("libil2cpp.so", "0xF7764C", UpdateForwardSpeedTarget, old_UpdateForwardSpeedTarget);
        HOOK_LIB("libil2cpp.so", "0xAFAE48", Update_DizzyStarsEffectsController, old_Update_DizzyStarsEffectsController);
        HOOK_LIB("libil2cpp.so", "0xABB58C", Update_PickupDetector, old_Update_PickupDetector);
        HOOK_LIB("libil2cpp.so", "0xF77048", CharacterMotor_Update, old_CharacterMotor_Update);
        HOOK_LIB("libil2cpp.so", "0xF77764", get_MaxSpeed, old_get_MaxSpeed);
        HOOK_LIB("libil2cpp.so", "0xF766D0", get_Gravity, old_get_Gravity);
        HOOK_LIB("libil2cpp.so", "0xF74E6C", get_JumpHeight, old_get_JumpHeight);
        HOOK_LIB("libil2cpp.so", "0xF75134", get_AirJumpHeight, old_get_AirJumpHeight);
        HOOK_LIB("libil2cpp.so", "0xF7797C", get_ColliderHeight, old_get_ColliderHeight);
        HOOK_LIB("libil2cpp.so", "0xF757D8", get_DiveSpeed, old_get_DiveSpeed);
        HOOK_LIB("libil2cpp.so", "0xF769EC", get_JumpLimit, old_get_JumpLimit);     
        HOOK_LIB("libil2cpp.so", "0xDAAD4C", RunStarted, old_RunStarted);            
        HOOK_LIB("libil2cpp.so", "0xFAE180", get_BaseMultiplier, old_get_BaseMultiplier);   
        HOOK_LIB("libil2cpp.so", "0x2255F28", hook_GetKey, orig_GetKey);         
        HOOK_LIB("libil2cpp.so", "0x2256174", hook_GetKeyHold, orig_GetKeyHold);         
        HOOK_LIB("libil2cpp.so", "0xC9D2E8", _SyboInput, old_SyboInput);      
        HOOK_LIB("libil2cpp.so", "0xF73F70", Update_CharacterInputController, old_Update_CharacterInputController);      
        HOOK_LIB("libil2cpp.so", "0xAC6F88", _PwpConstr, old_PwpConstr);   
        HOOK_LIB("libil2cpp.so", "0xBCDE30", AppManagers_Update, old_AppManagers_Update);   
        HOOK_LIB("libil2cpp.so", "0xC7D9F8", OnSequenceCompleted_Hooked, orig_OnSequenceCompleted);   
        HOOK_LIB("libil2cpp.so", "0xC7D5B8", GetFeaturedOrBuiltInCityID_Hooked, orig_GetFeaturedOrBuiltInCityID);   
        HOOK_LIB("libil2cpp.so", "0xDA9E80", new_get_Seeds, old_get_Seeds);   
        HOOK_LIB("libil2cpp.so", "0xD3622C", Kill_Hooked, orig_Kill);   
        HOOK_LIB("libil2cpp.so", "0xF78888", CheckFrontalImpact, old_CheckFrontalImpact);   
        HOOK_LIB("libil2cpp.so", "0xF78E44", CheckSideImpact, old_CheckSideImpact);   
        HOOK_LIB("libil2cpp.so", "0xD36064", IsAutoReviveEnabled, old_IsAutoReviveEnabled);   
        HOOK_LIB("libil2cpp.so", "0xC39390", get_IsRunTutorialActive, old_get_IsRunTutorialActive);   
        HOOK_LIB("libil2cpp.so", "0xD31338", CanGetOverEdge, old_CanGetOverEdge);   
        HOOK_LIB("libil2cpp.so", "0xE1FB98", GetCurrency, old_GetCurrency);   
        HOOK_LIB("libil2cpp.so", "0xE201A4", CanAfford1, old_CanAfford1);   
        HOOK_LIB("libil2cpp.so", "0xE201EC", CanAfford2, old_CanAfford2);   
        HOOK_LIB("libil2cpp.so", "0xB73BE0", get_IsOwned, old_get_IsOwned);   
        HOOK_LIB("libil2cpp.so", "0xB73D68", IsSkinOwned, old_IsSkinOwned);   
        HOOK_LIB("libil2cpp.so", "0xB7401C", IsOutfitLocked, old_IsOutfitLocked);      
        HOOK_LIB("libil2cpp.so", "0xB236B4", ProfileManagerUpdate, old_ProfileManagerUpdate); 
        HOOK_LIB("libil2cpp.so", "0xB0C6F8", get_IsIAP, old_get_IsIAP);  
        HOOK_LIB("libil2cpp.so", "0xACE254", IsFree, old_IsFree);  
        HOOK_LIB("libil2cpp.so", "0xDF9CE4", get_IsTierCompleted, old_get_IsTierCompleted);
        HOOK_LIB("libil2cpp.so", "0xAB9090", IsProductOwned, old_IsProductOwned);
        HOOK_LIB("libil2cpp.so", "0xBDC778", OnEnableTopRun, old_OnEnableTopRun);
        HOOK_LIB("libil2cpp.so", "0xDB1678", AddCoins, old_AddCoins);
        HOOK_LIB("libil2cpp.so", "0xB03584", get_OwnsCoinDoubler, old_get_OwnsCoinDoubler);
        HOOK_LIB("libil2cpp.so", "0xABD27C", HandleCoinsCollected, old_HandleCoinsCollected);
        HOOK_LIB("libil2cpp.so", "0xDB12C0", new_get_TotalCoins, old_get_TotalCoins);
        HOOK_LIB("libil2cpp.so", "0xB03C68", get_CoinsPickedUp, old_get_CoinsPickedUp);
        HOOK_LIB("libil2cpp.so", "0xBB6D3C", IncreaseCost, old_IncreaseCost);
        HOOK_LIB("libil2cpp.so", "0xBB6D08", OnRevivedWithCurrency, old_OnRevivedWithCurrency);
        HOOK_LIB("libil2cpp.so", "0xD87B9C", Update_ReviveTimeData, old_Update_ReviveTimeData);
        HOOK_LIB("libil2cpp.so", "0xDC2A08", UpdateEndRunSlice, _UpdateEndRunSlice);
        HOOK_LIB("libil2cpp.so", "0xA8E89C", reviveEndScreenDelay, _reviveEndScreenDelay);
        HOOK_LIB("libil2cpp.so", "0xDB1308", new_getDistance, old_getDistance);
        HOOK_LIB("libil2cpp.so", "0xDB08E0", ReviveWithKeys, old_ReviveWithKeys);
        HOOK_LIB("libil2cpp.so", "0xDB0770", NoDelay, _NoDelay);
        HOOK_LIB("libil2cpp.so", "0xA8BA70", PauseButtonClicked, old_PauseButtonClicked);
        HOOK_LIB("libil2cpp.so", "0xDB5E74", GetCountdownTime, old_GetCountdownTime);
        HOOK_LIB("libil2cpp.so", "0xBB6E04", GetReviveCost, old_GetReviveCost);
        HOOK_LIB("libil2cpp.so", "0xDEC4A8", PlayerName, old_PlayerName);
        HOOK_LIB("libil2cpp.so", "0xDED9E0", Username, old_Username);
        HOOK_LIB("libil2cpp.so", "0xDEDD48", HoverboardName, old_HoverboardName);
        HOOK_LIB("libil2cpp.so", "0xDEDF18", HoverboardPowerName, old_HoverboardPowerName);
        HOOK_LIB("libil2cpp.so", "0xDEE27C", CityName, old_CityName);
        HOOK_LIB("libil2cpp.so", "0xDEE348", MissionDescriptionName, old_MissionDescriptionName);
        HOOK_LIB("libil2cpp.so", "0xDEF930", AchievementHeaderName, old_AchievementHeaderName);
        HOOK_LIB("libil2cpp.so", "0xDEF9C4", AchievementDescriptionName, old_AchievementDescriptionName);
        HOOK_LIB("libil2cpp.so", "0xD09164", WordHuntName, old_WordHuntName);
        HOOK_LIB("libil2cpp.so", "0xDEE204", CountryName, old_CountryName);
        HOOK_LIB("libil2cpp.so", "0xB03D34", UpdateEndRunSequence, _UpdateEndRunSequence);
        HOOK_LIB("libil2cpp.so", "0xED4EB4", Update_SliceManager, old_Update_SliceManager);
        HOOK_LIB("libil2cpp.so", "0xE1D640", PrepareBackgroundForView, old_PrepareBackgroundForView);
        HOOK_LIB("libil2cpp.so", "0xBD4C6C", Show, old_Show);
        HOOK_LIB("libil2cpp.so", "0xA9A030", OnPopulateMesh, old_OnPopulateMesh);
        HOOK_LIB("libil2cpp.so", "0xC92920", set_Visible, old_set_Visible);
        HOOK_LIB("libil2cpp.so", "0xD2F258", HandleOnChangeTrack, old_HandleOnChangeTrack);
        HOOK_LIB("libil2cpp.so", "0xD2F450", HandleOnStumble, old_HandleOnStumble);
        HOOK_LIB("libil2cpp.so", "0xD2F580", OnCoinPickedUp, old_OnCoinPickedUp);
        HOOK_LIB("libil2cpp.so", "0xD2F6C8", OnNonCoinPickupPickedUp, old_OnNonCoinPickupPickedUp);
        HOOK_LIB("libil2cpp.so", "0xD2F6D8", OnHeadstartEngagedOrIncreased, old_OnHeadstartEngagedOrIncreased);
        HOOK_LIB("libil2cpp.so", "0xD2F864", OnScoreBoosterAdded, old_OnScoreBoosterAdded);
        HOOK_LIB("libil2cpp.so", "0xC38954", PlayAudio, old_PlayAudio);
        HOOK_LIB("libil2cpp.so", "0xE4F030", SetMusicFilters, old_SetMusicFilters);
        HOOK_LIB("libil2cpp.so", "0xD02D88", UpdateSlideLootbox, old_UpdateSlideLootbox);
        HOOK_LIB("libil2cpp.so", "0xE450F0", IsActiveSetCompletedAndClaimed, old_IsActiveSetCompletedAndClaimed);
        HOOK_LIB("libil2cpp.so", "0xE40188", MissionSetValue, old_MissionSetValue);
        HOOK_LIB("libil2cpp.so", "0xE40188", IsValidWithAds, old_IsValidWithAds);
        HOOK_LIB("libil2cpp.so", "0xE8E51C", _CamUpdateGameplay, old_CamUpdateGameplay);
        HOOK_LIB("libil2cpp.so", "0xE8E83C", _CamUpdateMenu, old_CamUpdateMenu);
        HOOK_LIB("libil2cpp.so", "0xB744E8", BackgroundUpdate, old_BackgroundUpdate); 
        HOOK_LIB("libil2cpp.so", "0xE8EDDC", PlaySpeedStripes, old_PlaySpeedStripes);
        HOOK_LIB("libil2cpp.so", "0xE8EEC0", StopSpeedStripes, old_StopSpeedStripes);
        HOOK_LIB("libil2cpp.so", "0xE8FB7C", ApplyFollow, old_ApplyFollow);
        HOOK_LIB("libil2cpp.so", "0xE907DC", ApplyStop, old_ApplyStop);
        HOOK_LIB("libil2cpp.so", "0xE8DFFC", OnCharacterImpact, old_OnCharacterImpact);
        HOOK_LIB("libil2cpp.so", "0xF6874C", ShowDizzyStars, old_ShowDizzyStars);
        HOOK_LIB("libil2cpp.so", "0xF688FC", ShowHoverboardCrashEffect, old_ShowHoverboardCrashEffect);
        HOOK_LIB("libil2cpp.so", "0xF68D54", ShowRollDirt, old_ShowRollDirt);
        HOOK_LIB("libil2cpp.so", "0xF68C34", ShowBushLeaves, old_ShowBushLeaves);
        HOOK_LIB("libil2cpp.so", "0xF68E94", ShowGrind, old_ShowGrind);
        HOOK_LIB("libil2cpp.so", "0xF67F8C", ShowFlightPuffEffect, old_ShowFlightPuffEffect);
        HOOK_LIB("libil2cpp.so", "0xF68200", ShowPogostickEffects, old_ShowPogostickEffects);
        HOOK_LIB("libil2cpp.so", "0xF68354", ShowScoreBoosterEffects, old_ShowScoreBoosterEffects);
        HOOK_LIB("libil2cpp.so", "0xF68A04", ShowReviveEffect, old_ShowReviveEffect);
        HOOK_LIB("libil2cpp.so", "0xD33CBC", ShowSprayCan, old_ShowSprayCan);
        HOOK_LIB("libil2cpp.so", "0xABAE20", OnEnablePickupAnimation, old_OnEnablePickupAnimation);
        HOOK_LIB("libil2cpp.so", "0xF691E8", UpdateEffects, old_UpdateEffects);
        HOOK_LIB("libil2cpp.so", "0x1417268", new_fov, old_fov);
        HOOK_LIB("libil2cpp.so", "0xF68DF4", HideRollDirt, old_HideRollDirt);
        HOOK_LIB("libil2cpp.so", "0xF68F4C", HideGrind, old_HideGrind);
        HOOK_LIB("libil2cpp.so", "0xF68CC4", HideBushLeaves, old_HideBushLeaves);
        HOOK_LIB("libil2cpp.so", "0xF68858", HideDizzyStars, old_HideDizzyStars);
        HOOK_LIB("libil2cpp.so", "0x1241484", new_timescale, old_timescale);
        HOOK_LIB("libil2cpp.so", "0x222B1F4", new_audiospeed, old_audiospeed);
        HOOK_LIB("libil2cpp.so", "0xE4F564", PlayMusic, old_PlayMusic);
        HOOK_LIB("libil2cpp.so", "0xD30234", Update_CharacterAudio, old_Update_CharacterAudio);
        HOOK_LIB("libil2cpp.so", "0xABB9AC", PickUpHitPickups, old_PickUpHitPickups);
        HOOK_LIB("libil2cpp.so", "0xD48EA4", OnPickedUp, old_OnPickedUp);
        HOOK_LIB("libil2cpp.so", "0xDEAABC", PickUp, old_PickUp);
        HOOK_LIB("libil2cpp.so", "0xABDF9C", PickUpPogostick, old_PickUpPogostick);
        HOOK_LIB("libil2cpp.so", "0x1241380", hook_get_deltaTime, orig_get_deltaTime);
        HOOK_LIB("libil2cpp.so", "0xDC3ADC", hooked_StartRun, orig_StartRun);
        HOOK_LIB("libil2cpp.so", "0xE18870", PowerupLevelValue, old_PowerupLevelValue);
        HOOK_LIB("libil2cpp.so", "0xAC3FE0", UpdatePower, _UpdatePower);
        HOOK_LIB("libil2cpp.so", "0xAC7324", get_ShouldHideIndicator, old_get_ShouldHideIndicator);
        HOOK_LIB("libil2cpp.so", "0xB8D120", get_WithinHeadstartTimer, old_get_WithinHeadstartTimer);
        HOOK_LIB("libil2cpp.so", "0xB8D1D8", get_WithinBoosterTimer, old_get_WithinBoosterTimer);
        HOOK_LIB("libil2cpp.so", "0xB8D0A4", get_CanUseBooster, old_get_CanUseBooster);
        HOOK_LIB("libil2cpp.so", "0xD33C90", ShowHoverboard, old_ShowHoverboard);
        HOOK_LIB("libil2cpp.so", "0xF6F98C", ShowHoverboardV2, old_ShowHoverboardV2);
        HOOK_LIB("libil2cpp.so", "0xAC5DF0", TryToActivateHoverboard, old_TryToActivateHoverboard);
        HOOK_LIB("libil2cpp.so", "0xD32D60", ShowSneakers, old_ShowSneakers);
        HOOK_LIB("libil2cpp.so", "0xF6CB00", SetSuperSneakersState, old_SetSuperSneakersState);
        HOOK_LIB("libil2cpp.so", "0xDD2DD8", FinishFlight, old_FinishFlight);
        HOOK_LIB("libil2cpp.so", "0xD32ED4", ShowFlight, old_ShowFlight);
        HOOK_LIB("libil2cpp.so", "0xF6D980", SetFlightState, old_SetFlightState);
        HOOK_LIB("libil2cpp.so", "0xD33340", ShowPogostick, old_ShowPogostick);
        HOOK_LIB("libil2cpp.so", "0xD33484", ShowMagnet, old_ShowMagnet);
        HOOK_LIB("libil2cpp.so", "0xF6DB84", SetPogostickState, old_SetPogostickState);
        HOOK_LIB("libil2cpp.so", "0xF6C9F4", SetMagnetState, old_SetMagnetState);
        HOOK_LIB("libil2cpp.so", "0xABE32C", _PogostickUpdate, old_PogostickUpdate);
        HOOK_LIB("libil2cpp.so", "0xE81AEC", _JetpackUpdate, old_JetpackUpdate);
        HOOK_LIB("libil2cpp.so", "0xA93A8C", OnGliderEffectActivated, old_OnGliderEffectActivated);
        HOOK_LIB("libil2cpp.so", "0xBA719C", OnLowriderEffectActivated, old_OnLowriderEffectActivated);
        HOOK_LIB("libil2cpp.so", "0xC931D8", OnSpeedupEffectActivated, old_OnSpeedupEffectActivated);
        HOOK_LIB("libil2cpp.so", "0xB8E684", AnimateButtonGlow, old_AnimateButtonGlow);
        HOOK_LIB("libil2cpp.so", "0xAC6250", HandleMagnetPickedUp, old_HandleMagnetPickedUp);
        HOOK_LIB("libil2cpp.so", "0xAC638C", HandleJetpackPickedUp, old_HandleJetpackPickedUp);
        HOOK_LIB("libil2cpp.so", "0xAC64C8", HandleSuperSneakersPickedUp, old_HandleSuperSneakersPickedUp);
        HOOK_LIB("libil2cpp.so", "0xAC6604", HandleDoubleScorePickedUp, old_HandleDoubleScorePickedUp);
        HOOK_LIB("libil2cpp.so", "0xAC6740", HandleMysteryPowerupPickedUp, old_HandleMysteryPowerupPickedUp);
        HOOK_LIB("libil2cpp.so", "0xAC6D44", HandlePogostickPickedUp, old_HandlePogostickPickedUp);
        HOOK_LIB("libil2cpp.so", "0xD339CC", SpawnLoadedHoverboard, old_SpawnLoadedHoverboard);
        HOOK_LIB("libil2cpp.so", "0xAC5DEC", ItemUpdate, old_ItemUpdate);
        HOOK_LIB("libil2cpp.so", "0xE810E0", SpawnCoin, old_SpawnCoin);
        HOOK_LIB("libil2cpp.so", "0xA98448", Update_GuardAndDogBehaviour, old_Update_GuardAndDogBehaviour);
        HOOK_LIB("libil2cpp.so", "0xF74D60", new_Jump, old_Jump);
        HOOK_LIB("libil2cpp.so", "0xF75748", new_Dive, old_Dive);
        HOOK_LIB("libil2cpp.so", "0xF75CE4", new_ChangeLane, old_ChangeLane);
        HOOK_LIB("libil2cpp.so", "0xC9A170", new_SpawnEntities, old_SpawnEntities);
        HOOK_LIB("libil2cpp.so", "0xABABA0", new_Despawn, old_Despawn);
        HOOK_LIB("libil2cpp.so", "0xABBD80", PickupRotator_Update, old_PickupRotator_Update);
        HOOK_LIB("libil2cpp.so", "0xBE0708", new_IsDoneInitializing, old_IsDoneInitializing);
        HOOK_LIB("libil2cpp.so", "0xB07044", new_GetConstraint, old_GetConstraint);
        HOOK_LIB("libil2cpp.so", "0xD41D58", BeginChunkPlacement, old_BeginChunkPlacement);
        HOOK_LIB("libil2cpp.so", "0xF6E8BC", new_get_SpeedModifier, old_get_SpeedModifier);
        HOOK_LIB("libil2cpp.so", "0xE4B10C", MovingTrain_Update, old_MovingTrain_Update);
        HOOK_LIB("libil2cpp.so", "0xC9D068", hook_CheckSwipeDir, orig_CheckSwipeDir);
        HOOK_LIB("libil2cpp.so", "0xAAC950", Update_ShadowEffectController, old_Update_ShadowEffectController);
        HOOK_LIB("libil2cpp.so", "0xBB9564", Update_AgeSelectionSlider, old_Update_AgeSelectionSlider);
        HOOK_LIB("libil2cpp.so", "0xBB8EA0", Update_AgeGateHandler, old_Update_AgeGateHandler);
        HOOK_LIB("libil2cpp.so", "0xB1A02C", Update_DataHandlingHandler, old_Update_DataHandlingHandler);
        HOOK_LIB("libil2cpp.so", "0xB19100", Update_DataConsentHandler, old_Update_DataConsentHandler);
        HOOK_LIB("libil2cpp.so", "0xD06278", Update_PauseSlice, old_Update_PauseSlice);
        HOOK_LIB("libil2cpp.so", "0xDB2148", Update_RunStateCountdown, old_Update_RunStateCountdown);
        HOOK_LIB("libil2cpp.so", "0xE90CC0", Update_CameraRigController, old_Update_CameraRigController);
        SetRenderersEnabled = (void (*)(void*, bool))getAbsoluteAddress("libil2cpp.so", 0xF6AE50);
        SetMaterials = (void (*)(void*, void*))getAbsoluteAddress("libil2cpp.so", 0xF6AB24);
        ResetMaterials = (void (*)(void*))getAbsoluteAddress("libil2cpp.so", 0xF6AA24);
        Kill = (void (*)(void*, DeathCause))getAbsoluteAddress("libil2cpp.so", 0xD3622C);
        get_LastDeathCause = (DeathCause (*)(void*))getAbsoluteAddress("libil2cpp.so", 0xD3577C);
        get_transform = (void* (*)(void*))getAbsoluteAddress("libil2cpp.so", 0x141EB2C);
        set_rotationManual = (void (*)(void*, QuaternionManual))getAbsoluteAddress("libil2cpp.so", 0x1243D44);        
        set_rotation = (void (*)(void*, Quaternion))getAbsoluteAddress("libil2cpp.so", 0x1243D44);        
        set_localScale = (void (*)(void*, Vector4))getAbsoluteAddress("libil2cpp.so", 0x1244480);
        Teleport = (void (*)(void*, Vector3))getAbsoluteAddress("libil2cpp.so", 0xF72948);
        SetAnimationSpeed = (void (*)(void*, float))getAbsoluteAddress("libil2cpp.so", 0x2164C08);
        SyboInput_OnGestureInput = (void (*)(void*, int))getAbsoluteAddress("libil2cpp.so", 0xF73F10);
        SpawnHoverboard = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xAC5DEC);
        LoadCityAsync = (void (*)(void*, monoString*))getAbsoluteAddress("libil2cpp.so", 0xC7DA78);
        PrepareRoute = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xDAA14C);
        Jump = (bool (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xF74D60);
        Dive = (bool (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xF75748);
        Physics_Raycast_Hit = (bool (*)(Vector3, Vector3, RaycastHit*, float))getAbsoluteAddress("libil2cpp.so", 0x221A380);
        RaycastHit_get_collider = (void* (*)(RaycastHit*))getAbsoluteAddress("libil2cpp.so", 0x221C0C0);
        Component_get_gameObject = (void* (*)(void*))getAbsoluteAddress("libil2cpp.so", 0x141EB6C);
        Object_get_name = (monoString* (*)(void*))getAbsoluteAddress("libil2cpp.so", 0x19A7DC0);
        ChangeLane = (bool (*)(void *, int))getAbsoluteAddress("libil2cpp.so", 0xF75CE4);
        SetCurrency = (void (*)(void *, int, int))getAbsoluteAddress("libil2cpp.so", 0xE20050);
        WordHuntLetterPickedUp = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xD093EC);
        set_targetFrameRate = (void (*)(int))getAbsoluteAddress("libil2cpp.so", 0x14131C0);
        StartRun = (void (*)(void*))getAbsoluteAddress("libil2cpp.so", 0xDC3ADC);
        get_TotalCoins = (int (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xDB12C0);
        GetActiveSlice = (void* (*)(void*, monoString*))getAbsoluteAddress("libil2cpp.so", 0xED317C);
        HideSlice = (void (*)(void *, void*, void*, void*))getAbsoluteAddress("libil2cpp.so", 0xED3C0C);
        get_IsActive = (bool (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xF74398);
        set_RenderingPath = (void (*)(void *,int))getAbsoluteAddress("libil2cpp.so", 0x14172F8);
        SetBend = (void (*)(void*, BendSize))getAbsoluteAddress("libil2cpp.so", 0xB7C264);
        SetOrthographic = (void (*)(void*, bool))getAbsoluteAddress("libil2cpp.so", 0x14176D8);
        SetOrthographicSize = (void (*)(void*, float))getAbsoluteAddress("libil2cpp.so", 0x1417648);
        SetNearClipPlane = (void (*)(void*, float))getAbsoluteAddress("libil2cpp.so", 0x1417148);
        SetFarClipPlane = (void (*)(void*, float))getAbsoluteAddress("libil2cpp.so", 0x14171D8);
        SetAspect = (void (*)(void*, float))getAbsoluteAddress("libil2cpp.so", 0x1417AB0);
        ResetAspect = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0x1417B00);
        SetEDistance = (void (*) (float))getAbsoluteAddress("libil2cpp.so", 0x122BAF4);
        SetSDistance = (void (*) (float))getAbsoluteAddress("libil2cpp.so", 0x122BA7C);
        RotateXYZ = (void (*) (void*, float, float, float))getAbsoluteAddress("libil2cpp.so", 0x1244D68);
        SetFog = (void (*) (bool))getAbsoluteAddress("libil2cpp.so", 0x122BA08);
        SetFogColor = (void (*) (Color))getAbsoluteAddress("libil2cpp.so", 0x122BC40);
        set_Skybox = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0x122C3A4);  
        set_Color = (void (*)(void *, Color))getAbsoluteAddress("libil2cpp.so", 0x142B6D4); 
        PlayReviveEffect = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xE8ECFC);
        Method_PlaySpeedStripes = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xE8EDDC);
        Method_StopSpeedStripes = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xE8EEC0);
        set_startSize = (void (*)(void*, float))getAbsoluteAddress("libil2cpp.so", 0x21BE53C);
        set_startColor = (void (*)(void*, Color))getAbsoluteAddress("libil2cpp.so", 0x21BE6E0);
        set_pitch = (void (*)(void*, float))getAbsoluteAddress("libil2cpp.so", 0x222AE1C);
        set_timescale = (void (*)(float)) getAbsoluteAddress("libil2cpp.so", 0x1241484);
        Noclip = (void (*)(void *,bool))getAbsoluteAddress("libil2cpp.so", 0xF74844);
        get_deltaTime = (float (*)(void *))getAbsoluteAddress("libil2cpp.so", 0x1241380);
        get_unscaledDeltaTime = (float (*)(void *))getAbsoluteAddress("libil2cpp.so", 0x12413E8);
        get_ElapsedRunTime = (float (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xF744DC);
        SpawnPogostick = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xAC6D44);
        SpawnHoverboard = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xAC5DEC);
        SpawnMagnet = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xAC6250);
        SpawnJetPack = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xAC638C);
        SpawnSuperSneakers = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xAC64C8);
        SpawnMystery = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xAC6740); 
        SpawnDoubleScore = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xAC6604);
        MagnetPickedup = (void (*)(void*, int))getAbsoluteAddress("libil2cpp.so", 0xAC6250);
        JetpackPickedup = (void (*)(void*, int))getAbsoluteAddress("libil2cpp.so", 0xAC638C);
        SneakersPickedup = (void (*)(void*, int))getAbsoluteAddress("libil2cpp.so", 0xAC64C8);
        DoubleScorePickedup = (void (*)(void*, int))getAbsoluteAddress("libil2cpp.so", 0xAC6604);
        HoverboardPickedup = (void (*)(void*, int))getAbsoluteAddress("libil2cpp.so", 0xAC5DEC);
        PogostickPickedup = (void (*)(void*, int))getAbsoluteAddress("libil2cpp.so", 0xAC6D44);
        MysteryPowerupPickedup = (void (*)(void*, int))getAbsoluteAddress("libil2cpp.so", 0xAC6740);
        set_radius = (void (*)(void*, float))getAbsoluteAddress("libil2cpp.so", 0x221928C);
        ReviveWithKeysMethod = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xDB08E0);
        get_eulerAngles = (Vector3 (*)(void*))getAbsoluteAddress("libil2cpp.so", 0x1BADF48);
        SetSelectedMusic = (void (*)(void*, monoString*))getAbsoluteAddress("libil2cpp.so", 0xAA96A0);
        Input_get_touchCount  = (int (*)())getAbsoluteAddress("libil2cpp.so", 0x22564FC);
        Input_GetTouch = (Touch (*)(int))getAbsoluteAddress("libil2cpp.so", 0x22560A8);
        Touch_get_position = (Vector2 (*)(void*))getAbsoluteAddress("libil2cpp.so", 0x2257804);
        Touch_get_phase = (int (*)(void*))getAbsoluteAddress("libil2cpp.so", 0x225780C);
        get_rotation = (Quaternion (*)(void*))getAbsoluteAddress("libil2cpp.so", 0x1243CC0);
        set_time = (void (*)(void*, float))getAbsoluteAddress("libil2cpp.so", 0x222B284);
        get_position = (Vector3 (*)(void*))getAbsoluteAddress("libil2cpp.so", 0x12437B0);
        get_localScale = (Vector3 (*)(void*))getAbsoluteAddress("libil2cpp.so", 0x12443D0);
        set_localPosition = (void (*)(void*, Vector3))getAbsoluteAddress("libil2cpp.so", 0x12439B8);
        set_localPositionManual = (void (*)(void*, Vector3Manual))getAbsoluteAddress("libil2cpp.so", 0x1244480);
        ToggleShadow = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xAACD08);
        get_bones = (void* (*)(void*))getAbsoluteAddress("libil2cpp.so", 0x123735C);
        get_name  = (void* (*)(void*))getAbsoluteAddress("libil2cpp.so", 0x19A7DC0);
        DoCatchup = (void (*)(void*, float))getAbsoluteAddress("libil2cpp.so", 0xA9904C);
        get_defaultMaterial = (void* (*)(void *))getAbsoluteAddress("libil2cpp.so", 0x14427E4);
        DoCatchupDecayTween = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xA9909C);
        UpdateSelection = (void (*)(void*, int))getAbsoluteAddress("libil2cpp.so", 0xBB9390);
        set_Age = (void (*)(void*, int))getAbsoluteAddress("libil2cpp.so", 0xBB9298);
        HandleAgeConfirmed = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xBB8C94);
        OkButtonPressed = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xB19E80);
        AcceptConsent = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xB18DD8);
        OnStartRig = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xE90BC8);
        OnResetRig = (void (*)(void *))getAbsoluteAddress("libil2cpp.so", 0xE90C44);
        #else       
        #endif       
        return NULL;
}
extern "C"
JNIEXPORT jobjectArray
JNICALL
Java_meina_ai_modmenu_FloatingModMenuService_getFeatureList(JNIEnv *env, jobject context) {
    jobjectArray ret;
    MyToast(env, context, OBFUSCATE("Annette Initialized."), Toast::LENGTH_SHORT);
    const char *features[] = {
            OBFUSCATE("RichTextView_Mods that have (!) required to be enabled before the game fully loads."),      
            OBFUSCATE("509_Button_Config Manager"),                       
            OBFUSCATE("Collapse_Chams"),
            OBFUSCATE("0_CollapseAdd_Spinner_Chams_OFF,Player,Train,Lane,Hitbox (Stumble),User Interface,Every Texture"),
            OBFUSCATE("1_CollapseAdd_CheckBox_Default Chams"), 
            OBFUSCATE("2_CollapseAdd_CheckBox_Shading Chams"), 
            OBFUSCATE("3_CollapseAdd_CheckBox_Wireframe Chams"), 
            OBFUSCATE("4_CollapseAdd_CheckBox_Glow Chams"), 
            OBFUSCATE("5_CollapseAdd_CheckBox_Outline Chams"), 
            OBFUSCATE("6_CollapseAdd_CheckBox_Rainbow Chams"), 
            OBFUSCATE("7_CollapseAdd_SeekBar_Line Width_0_12"),
            OBFUSCATE("8_CollapseAdd_SeekBar_Color R_0_255"),
            OBFUSCATE("9_CollapseAdd_SeekBar_Color G_0_255"),
            OBFUSCATE("10_CollapseAdd_SeekBar_Color B_0_255"),
            OBFUSCATE("Collapse_Map"),
            //OBFUSCATE("CollapseAdd_ButtonLink_Seeds Documentation_https:
            OBFUSCATE("11_CollapseAdd_InputValue_Seeds"),
            OBFUSCATE("407_CollapseAdd_Spinner_City Selector_Marrakesh,Seoul 2019,Amsterdam,Barcelona,Berlin,Copenhagen,Copenhagen Viking,Copenhagen Superrunner,Monaco,Zurich,Miami,Moscow,Rio,San Francisco,Sydney,The North Pole,Tokyo,Bali,Arabia,Bangkok,Buenos Aires,Cairo,Chicago,Hawaii,Hong Kong,Iceland,Peru,Beijing,Houston,St. Petersburg,Edinburgh,Little Rock,Miami NFL,Cambridge Halloween,Seattle,Space Station,Journey to the East,Oxford,Mumbai,New York,New York Play2Plant,Paris,Changan,Venice Beach,Las Vegas,Subway Classic,Vancouver Spring,Sky City,Lunar New Year,Subway City,Greece,Shenzhen"),
            OBFUSCATE("378_CollapseAdd_Button_Change City"),
            OBFUSCATE("408_CollapseAdd_CheckBox_Randomize City On Death"),
            OBFUSCATE("12_CollapseAdd_CheckBox_Remove All Coins And Powerups"),
            OBFUSCATE("13_CollapseAdd_CheckBox_No Pickup Despawn"),
            OBFUSCATE("14_CollapseAdd_CheckBox_No Pickup Rotation"),
            OBFUSCATE("15_CollapseAdd_CheckBox_Invisible Track (!)"),
            OBFUSCATE("117_CollapseAdd_CheckBox_Remove City Model (!)"),
            OBFUSCATE("286_CollapseAdd_CheckBox_Destroy The Map"),
            OBFUSCATE("258_CollapseAdd_CheckBox_Underground"),
            OBFUSCATE("16_CollapseAdd_SeekBar_Pickup Rotation Speed_0_8000"),
            OBFUSCATE("259_CollapseAdd_SeekBar_Pickup Rotation Offset_0_100"),
            OBFUSCATE("251_CollapseAdd_SeekBar_Coin Length_0_200"),
            OBFUSCATE("CollapseAdd_Category_Transformation"),
            OBFUSCATE("335_CollapseAdd_SeekBar_Pickup Size X_0_13"),
            OBFUSCATE("336_CollapseAdd_SeekBar_Pickup Size Y_0_13"),
            OBFUSCATE("337_CollapseAdd_SeekBar_Pickup Size Z_0_13"),
            OBFUSCATE("CollapseAdd_Category_Moving Trains"),
            OBFUSCATE("242_CollapseAdd_CheckBox_Toggle Spinbot X"),
            OBFUSCATE("243_CollapseAdd_CheckBox_Toggle Spinbot Y"),          
            OBFUSCATE("244_CollapseAdd_CheckBox_Toggle Spinbot Z"),
            OBFUSCATE("245_CollapseAdd_CheckBox_Toggle Crazy Spinbot"),    
            OBFUSCATE("503_CollapseAdd_SeekBar_Spinbot X Speed_1_100"),
            OBFUSCATE("504_CollapseAdd_SeekBar_Spinbot Y Speed_1_100"),
            OBFUSCATE("505_CollapseAdd_SeekBar_Spinbot Z Speed_1_100"),
            OBFUSCATE("CollapseAdd_Category_Transformation"),     
            OBFUSCATE("239_CollapseAdd_SeekBar_Train Size X_0_13"),
            OBFUSCATE("240_CollapseAdd_SeekBar_Train Size Y_0_13"),
            OBFUSCATE("241_CollapseAdd_SeekBar_Train Size Z_0_13"),
            OBFUSCATE("347_CollapseAdd_CheckBox_Enable Custom Rotation"),     
            OBFUSCATE("348_CollapseAdd_SeekBar_X Rotation_0_360"),
            OBFUSCATE("349_CollapseAdd_SeekBar_Y Rotation_0_360"),
            OBFUSCATE("350_CollapseAdd_SeekBar_Z Rotation_0_360"),
            OBFUSCATE("CollapseAdd_Category_Speed"),
            OBFUSCATE("37_CollapseAdd_SeekBar_Train Speed_0_15"),
            OBFUSCATE("38_CollapseAdd_CheckBox_Stop Moving Trains"),
            OBFUSCATE("Collapse_Player"),
            OBFUSCATE("17_CollapseAdd_CheckBox_Infinite Jumps"),
            OBFUSCATE("18_CollapseAdd_CheckBox_No Stumble"),
            OBFUSCATE("19_CollapseAdd_CheckBox_No Boundary Limit"),
            OBFUSCATE("151_CollapseAdd_CheckBox_No Boundary Impact"),
            OBFUSCATE("20_CollapseAdd_CheckBox_No Gravity"),
            OBFUSCATE("130_CollapseAdd_CheckBox_Clip Into Trains"),
            OBFUSCATE("132_CollapseAdd_CheckBox_Enable Dirt Trail Glitch"),           
            OBFUSCATE("310_CollapseAdd_CheckBox_Invisible Player"),
            OBFUSCATE("23_CollapseAdd_CheckBox_Freeze Player"),
            OBFUSCATE("24_CollapseAdd_CheckBox_Freeze Animations"),
            OBFUSCATE("25_CollapseAdd_CheckBox_No Animations"),
            OBFUSCATE("26_CollapseAdd_CheckBox_No Animations Randomness"),
            OBFUSCATE("27_CollapseAdd_CheckBox_No Animations Override"),
            OBFUSCATE("28_CollapseAdd_CheckBox_No Start Run Transition"),
            OBFUSCATE("29_CollapseAdd_CheckBox_No Character Rotation"),
            OBFUSCATE("30_CollapseAdd_CheckBox_Instant Lane Change"),
            OBFUSCATE("170_CollapseAdd_CheckBox_No Player Increase Speed"),
            OBFUSCATE("CollapseAdd_Category_Soild Color Customization"),      
            OBFUSCATE("510_CollapseAdd_CheckBox_Enable Soild Color Customization"),
            OBFUSCATE("511_CollapseAdd_SeekBar_Soild Color_0_62"),
            OBFUSCATE("512_CollapseAdd_CheckBox_Rainbow Soild Color Texture"),
            OBFUSCATE("513_CollapseAdd_SeekBar_Rainbow Effect Speed_5_30"), 
            OBFUSCATE("22_CollapseAdd_Spinner_Character Texture_Default, Soild Color, No Texture"),
            OBFUSCATE("CollapseAdd_Category_Sliders"),        
            OBFUSCATE("31_CollapseAdd_SeekBar_Speed_-2000_2000"),
            OBFUSCATE("32_CollapseAdd_SeekBar_Jump Height_0_2000"),
            OBFUSCATE("116_CollapseAdd_SeekBar_Jump Limit_0_100"),
            OBFUSCATE("33_CollapseAdd_SeekBar_Air Jump Height_0_2000"),
            OBFUSCATE("34_CollapseAdd_SeekBar_Dive Height_-2000_2000"),
            OBFUSCATE("171_CollapseAdd_SeekBar_Collider Height_0_2000"),
            OBFUSCATE("250_CollapseAdd_SeekBar_Dizzy Stars Height_-5_30"),
            OBFUSCATE("205_CollapseAdd_SeekBar_Gravity_-2000_0"),
            OBFUSCATE("249_CollapseAdd_SeekBar_Start Run Transition_0_5"),
            OBFUSCATE("255_CollapseAdd_SeekBar_Pickup Range_1_500"),
            OBFUSCATE("396_CollapseAdd_SeekBar_Coyote Time_-1_50"),
            OBFUSCATE("35_CollapseAdd_SeekBar_Slow Lane Change Speed (s)_0_5"),
            OBFUSCATE("271_CollapseAdd_SeekBar_Fast Lane Change Speed (s)_0_3"),
            OBFUSCATE("403_CollapseAdd_Button_Self Elimation"),
            OBFUSCATE("CollapseAdd_Category_Transformation"),
            OBFUSCATE("142_CollapseAdd_SeekBar_Player Size X_0_13"),
            OBFUSCATE("143_CollapseAdd_SeekBar_Player Size Y_0_13"),
            OBFUSCATE("144_CollapseAdd_SeekBar_Player Size Z_0_13"),
            OBFUSCATE("339_CollapseAdd_CheckBox_Enable Custom Rotation"),     
            OBFUSCATE("340_CollapseAdd_SeekBar_X Rotation_0_360"),
            OBFUSCATE("341_CollapseAdd_SeekBar_Y Rotation_0_360"),
            OBFUSCATE("342_CollapseAdd_SeekBar_Z Rotation_0_360"),
            OBFUSCATE("410_CollapseAdd_CheckBox_Enable Custom Position On New Run"),     
            OBFUSCATE("411_CollapseAdd_InputFloat_Player Position X"),
            OBFUSCATE("412_CollapseAdd_InputFloat_Player Position Y"),
            OBFUSCATE("413_CollapseAdd_InputFloat_Player Position Z"),
            OBFUSCATE("414_CollapseAdd_Button_Set Player Position"),         
            OBFUSCATE("CollapseAdd_Category_Miscellaneous"),      
            OBFUSCATE("376_CollapseAdd_InputFloat_Animation Speed"),
            OBFUSCATE("36_CollapseAdd_InputValue_Score Multiplier"),
            OBFUSCATE("CollapseAdd_Category_Input"),
            OBFUSCATE("390_CollapseAdd_CheckBox_Enable Keyboard Input"),
            OBFUSCATE("523_CollapseAdd_CheckBox_Smart Auto-Dodge"),
            OBFUSCATE("247_CollapseAdd_CheckBox_Auto Bunny Hopping"),
            OBFUSCATE("248_CollapseAdd_CheckBox_Auto Dive"),
            OBFUSCATE("291_CollapseAdd_CheckBox_Auto Change Lane Right"),
            OBFUSCATE("292_CollapseAdd_CheckBox_Auto Change Lane Left"),
            OBFUSCATE("332_CollapseAdd_CheckBox_No Lane Change Delay"),
            OBFUSCATE("CollapseAdd_RichTextView_This still not remove the restriction when moving between lanes, it just remove the 1.5ms delay. I have no idea why it exists."),    
            OBFUSCATE("CollapseAdd_Category_Teleportation"),
            OBFUSCATE("290_CollapseAdd_Spinner_Teleport Distance_500m,1000m,1500m,2000m"),
            OBFUSCATE("264_CollapseAdd_Button_Teleport"),
            OBFUSCATE("265_CollapseAdd_Button_Teleport Boundary Left"),
            OBFUSCATE("266_CollapseAdd_Button_Teleport Boundary Right"),
            OBFUSCATE("267_CollapseAdd_Button_Teleport Between Lane Left"),
            OBFUSCATE("268_CollapseAdd_Button_Teleport Between Lane Right"),
            OBFUSCATE("CollapseAdd_Category_God Mode"),
            OBFUSCATE("39_CollapseAdd_CheckBox_GodMode V1"),
            OBFUSCATE("40_CollapseAdd_CheckBox_GodMode V2"),
            OBFUSCATE("41_CollapseAdd_CheckBox_GodMode V3"),
            OBFUSCATE("42_CollapseAdd_CheckBox_GodMode V4 (Tutorial)"),
            OBFUSCATE("252_CollapseAdd_CheckBox_GodMode V5 (Teleportation)"),
            OBFUSCATE("Collapse_Game Manager"),
            OBFUSCATE("CollapseAdd_Category_Wallet Currencies"),
            OBFUSCATE("43_CollapseAdd_CheckBox_Unlimited Everything"),
            OBFUSCATE("369_CollapseAdd_Spinner_Set Currency Type_Coins,Keys,Hoverboards,Headstarts,Score Boosters,Event Coins,Jake's Spraycan,Fresh's Boombox,Tricky's Hat,Spike's Guitar,Yutani's UFO"),
            OBFUSCATE("370_CollapseAdd_InputValue_Set Currency Value"),
            OBFUSCATE("371_CollapseAdd_Button_Set Value"),
            OBFUSCATE("44_CollapseAdd_CheckBox_Unlock All Characters & Skins"),
            OBFUSCATE("45_CollapseAdd_CheckBox_Free In-app Purchase (Google Play Bypass)"),
            OBFUSCATE("272_CollapseAdd_CheckBox_Free All Products"),
            OBFUSCATE("46_CollapseAdd_CheckBox_Unlock All Achievements"),         
            OBFUSCATE("372_CollapseAdd_CheckBox_Purchased Shop"),    
            OBFUSCATE("207_CollapseAdd_CheckBox_Break The Top Run"),            
            OBFUSCATE("126_CollapseAdd_CheckBox_Always 0 Coins"),
            OBFUSCATE("273_CollapseAdd_CheckBox_Double Coins"),
            OBFUSCATE("146_CollapseAdd_InputValue_End Run Coins"),
            OBFUSCATE("379_CollapseAdd_Button_Instant Word Hunt Pickup"),
            OBFUSCATE("CollapseAdd_Category_FPS"),
            OBFUSCATE("123_CollapseAdd_InputValue_FPS Limiter"),
            OBFUSCATE("CollapseAdd_Category_Revive"),
            OBFUSCATE("136_CollapseAdd_CheckBox_Freeze Revive Cost"),
            OBFUSCATE("47_CollapseAdd_CheckBox_Revive With Bonus Powerups"),
            OBFUSCATE("48_CollapseAdd_CheckBox_Unlimited Revive Time"),
            OBFUSCATE("113_CollapseAdd_CheckBox_Instant Leave"),
            OBFUSCATE("405_CollapseAdd_CheckBox_Fast Reset"),
            OBFUSCATE("424_CollapseAdd_CheckBox_Reset On Coin Pickup"),
            OBFUSCATE("49_CollapseAdd_CheckBox_No Keys Revive"),
            OBFUSCATE("288_CollapseAdd_CheckBox_0 Key Revive"),
            OBFUSCATE("287_CollapseAdd_CheckBox_No Delay Dismiss"),
            OBFUSCATE("145_CollapseAdd_InputValue_2048_Revive Cost"),
            OBFUSCATE("404_CollapseAdd_InputValue_Revive Time"),
            OBFUSCATE("CollapseAdd_Category_Pause & Countdown Time"),
            OBFUSCATE("199_CollapseAdd_CheckBox_No Pause"),
            OBFUSCATE("50_CollapseAdd_CheckBox_No Pause Countdown"),
            OBFUSCATE("51_CollapseAdd_InputValue_Pause Countdown Time"),
            OBFUSCATE("CollapseAdd_Category_Game UI"),
            OBFUSCATE("406_CollapseAdd_CheckBox_Responsive GUI"),
            OBFUSCATE("129_CollapseAdd_CheckBox_Hide GUI"),
            OBFUSCATE("107_CollapseAdd_CheckBox_No Background"),
            OBFUSCATE("108_CollapseAdd_CheckBox_No GUI Topbar"),
            OBFUSCATE("109_CollapseAdd_CheckBox_Show GUI Hitboxes"),
            OBFUSCATE("115_CollapseAdd_CheckBox_Show Speedometer"),
            OBFUSCATE("510_CollapseAdd_CheckBox_Enable GUI Color Customization"),
            OBFUSCATE("511_CollapseAdd_SeekBar_GUI Color_0_62"),
            OBFUSCATE("512_CollapseAdd_CheckBox_Rainbow GUI Texture"),
            OBFUSCATE("513_CollapseAdd_SeekBar_Rainbow Effect Speed_5_30"), 
            OBFUSCATE("CollapseAdd_Category_Text Manager"),
            OBFUSCATE("CollapseAdd_Category_Characters"),
            OBFUSCATE("215_CollapseAdd_CheckBox_Change Character Name"),
            OBFUSCATE("216_CollapseAdd_InputText_Character Name"),
            OBFUSCATE("353_CollapseAdd_CheckBox_Change Toprun Username"),
            OBFUSCATE("354_CollapseAdd_InputText_Toprun Username"),
            OBFUSCATE("CollapseAdd_Category_Hoverboard"),
            OBFUSCATE("219_CollapseAdd_CheckBox_Change Hoverboard Name"),
            OBFUSCATE("220_CollapseAdd_InputText_Hoverboard Name"),
            OBFUSCATE("293_CollapseAdd_CheckBox_Change Hoverboard Power Name"),
            OBFUSCATE("294_CollapseAdd_InputText_Hoverboard Power Name"),
            OBFUSCATE("CollapseAdd_Category_City"),
            OBFUSCATE("221_CollapseAdd_CheckBox_Change City Name"),
            OBFUSCATE("222_CollapseAdd_InputText_City Name"),
            OBFUSCATE("CollapseAdd_Category_Missions"),
            OBFUSCATE("223_CollapseAdd_CheckBox_Change Mission Description Name"),
            OBFUSCATE("224_CollapseAdd_InputText_Mission Description Name"),
            OBFUSCATE("CollapseAdd_Category_Achievements"),
            OBFUSCATE("225_CollapseAdd_CheckBox_Change Achievement Title Name"),
            OBFUSCATE("226_CollapseAdd_InputText_Achivement Title Name"),
            OBFUSCATE("227_CollapseAdd_CheckBox_Change Achievement Description Name"),
            OBFUSCATE("228_CollapseAdd_InputText_Achivement Description Name"),
            OBFUSCATE("CollapseAdd_Category_Word Hunt"),
            OBFUSCATE("229_CollapseAdd_CheckBox_Change Current Word Hunt"),
            OBFUSCATE("230_CollapseAdd_InputText_Word Hunt"),   
            OBFUSCATE("CollapseAdd_Category_Country"),
            OBFUSCATE("262_CollapseAdd_CheckBox_Change Country Name"),
            OBFUSCATE("263_CollapseAdd_InputText_Country Name"),   
            OBFUSCATE("CollapseAdd_Category_Sounds"),
            OBFUSCATE("508_CollapseAdd_CheckBox_Legacy Music Mechanic"),
            OBFUSCATE("79_CollapseAdd_CheckBox_No Stumble Sound"),
            OBFUSCATE("80_CollapseAdd_CheckBox_No Lane Change Sound"),
            OBFUSCATE("81_CollapseAdd_CheckBox_No Pickup Coin Sound"),
            OBFUSCATE("82_CollapseAdd_CheckBox_No Powerup Sound"),
            OBFUSCATE("83_CollapseAdd_CheckBox_No Headstart Sound"),
            OBFUSCATE("84_CollapseAdd_CheckBox_No Score Booster Sound"),
            OBFUSCATE("206_CollapseAdd_CheckBox_No Moving Train Sound"),
            OBFUSCATE("85_CollapseAdd_CheckBox_No Music Filter"),
            OBFUSCATE("CollapseAdd_Category_Soundboard"),
            OBFUSCATE("-1000_CollapseAdd_playMusic_Coin"),
            OBFUSCATE("-1001_CollapseAdd_playMusic_Death"),
            OBFUSCATE("-1002_CollapseAdd_playMusic_Guard Game Start"),
            OBFUSCATE("-1003_CollapseAdd_playMusic_Guard Proximity Loop"),
            OBFUSCATE("-1004_CollapseAdd_playMusic_Mission Reward"),
            OBFUSCATE("-1005_CollapseAdd_playMusic_Mystery Box Open"),
            OBFUSCATE("-1006_CollapseAdd_playMusic_Power Down"),
            OBFUSCATE("-1007_CollapseAdd_playMusic_Power Up"),
            OBFUSCATE("-1008_CollapseAdd_playMusic_Revive"),
            OBFUSCATE("-1009_CollapseAdd_playMusic_Slide In Letters"),
            OBFUSCATE("-1010_CollapseAdd_playMusic_Stumble"),
            OBFUSCATE("-1011_CollapseAdd_playMusic_Stumble Bush"),
            OBFUSCATE("-1012_CollapseAdd_playMusic_Stumble Side"),
            OBFUSCATE("CollapseAdd_Category_Musics"),
            OBFUSCATE("-1013_CollapseAdd_playMusic_Music #1"),
            OBFUSCATE("-1014_CollapseAdd_playMusic_Music #2"),
            OBFUSCATE("-1015_CollapseAdd_playMusic_Music #3"),
            OBFUSCATE("-1016_CollapseAdd_playMusic_Music #4"),
            OBFUSCATE("-1017_CollapseAdd_playMusic_Music #5"),  
            OBFUSCATE("CollapseAdd_Category_Extra"),
            OBFUSCATE("364_CollapseAdd_CheckBox_Fast Mystery Box Open"),
            OBFUSCATE("270_CollapseAdd_CheckBox_Auto Complete Missions"),
            OBFUSCATE("174_CollapseAdd_CheckBox_No Missions Ads Skip"),
            OBFUSCATE("269_CollapseAdd_InputValue_Mission Set"),
            OBFUSCATE("Collapse_Camera"),                
            OBFUSCATE("CollapseAdd_Category_Camera View"),
            OBFUSCATE("326_CollapseAdd_Spinner_2D Mode_OFF,Right,Left"), 
            OBFUSCATE("331_CollapseAdd_SeekBar_Camera Spinbot Speed_1_100"),
            OBFUSCATE("328_CollapseAdd_CheckBox_X Camera Spin"),    
            OBFUSCATE("329_CollapseAdd_CheckBox_Y Camera Spin"),    
            OBFUSCATE("330_CollapseAdd_CheckBox_Z Camera Spin"),   
            OBFUSCATE("309_CollapseAdd_CheckBox_First Person View"),
            OBFUSCATE("419_CollapseAdd_CheckBox_Deferred Shading"),
            OBFUSCATE("506_CollapseAdd_CheckBox_Freecam"),
            OBFUSCATE("CollapseAdd_Category_Camera Customizer"),
            OBFUSCATE("322_CollapseAdd_CheckBox_Enable Custom Position"),     
            OBFUSCATE("323_CollapseAdd_SeekBar_X Position_-360_360"),
            OBFUSCATE("324_CollapseAdd_SeekBar_Y Position_-360_360"),
            OBFUSCATE("325_CollapseAdd_SeekBar_Z Position_-360_360"),
            OBFUSCATE("311_CollapseAdd_CheckBox_Enable Custom Rotation"),     
            OBFUSCATE("312_CollapseAdd_SeekBar_X Rotation_0_360"),
            OBFUSCATE("313_CollapseAdd_SeekBar_Y Rotation_0_360"),
            OBFUSCATE("314_CollapseAdd_SeekBar_Z Rotation_0_360"),
            OBFUSCATE("CollapseAdd_Category_Curve Track"),
            OBFUSCATE("162_CollapseAdd_CheckBox_Enable Curved Tracks"),
            OBFUSCATE("360_CollapseAdd_CheckBox_Enable Auto Bend"),            
            OBFUSCATE("361_CollapseAdd_SeekBar_Auto Bend Strength_0_30"),
            OBFUSCATE("362_CollapseAdd_SeekBar_Auto Bend Speed_0_25"),
            OBFUSCATE("168_CollapseAdd_SeekBar_Curve X_-20_20"),
            OBFUSCATE("169_CollapseAdd_SeekBar_Curve Y_-20_20"),
            OBFUSCATE("CollapseAdd_Category_BHop Strafing"),
            OBFUSCATE("365_CollapseAdd_CheckBox_Enable Strafing"),            
            OBFUSCATE("366_CollapseAdd_SeekBar_Amplitude_0_360"),
            OBFUSCATE("367_CollapseAdd_SeekBar_Strafing Speed_0_25"),
            OBFUSCATE("423_CollapseAdd_InputFloat_Strafing Speed"),
            OBFUSCATE("CollapseAdd_Category_Orthographic"),
            OBFUSCATE("256_CollapseAdd_CheckBox_Enable Orthographic Camera"),
            OBFUSCATE("257_CollapseAdd_SeekBar_Orthographic Size_0_100"),
            OBFUSCATE("CollapseAdd_Category_Nearclip & Farclip"),
            OBFUSCATE("274_CollapseAdd_SeekBar_Nearclip Distance_0_1000"),
            OBFUSCATE("275_CollapseAdd_SeekBar_Farclip Distance_0_1000"),
            OBFUSCATE("296_CollapseAdd_SeekBar_Aspect Ratio_-20_20"),
            OBFUSCATE("420_CollapseAdd_Button_Reset Aspect"),
            OBFUSCATE("CollapseAdd_Category_Fog"),      
            OBFUSCATE("147_CollapseAdd_CheckBox_Enable Fog Customization"),
            OBFUSCATE("359_CollapseAdd_CheckBox_Enable Rainbow Effect"),
            OBFUSCATE("374_CollapseAdd_SeekBar_Rainbow Effect Speed_5_30"),
            OBFUSCATE("148_CollapseAdd_SeekBar_Fog Start Distance_0_2000"),
            OBFUSCATE("149_CollapseAdd_SeekBar_Fog End Distance_0_2000"),
            OBFUSCATE("150_CollapseAdd_SeekBar_Fog Color_0_62"),
            OBFUSCATE("CollapseAdd_Category_Sky Color Customization"),
            OBFUSCATE("392_CollapseAdd_CheckBox_Enable Sky Color Customization"),
            OBFUSCATE("394_CollapseAdd_CheckBox_Enable Rainbow Sky Effect"),
            OBFUSCATE("393_CollapseAdd_SeekBar_Sky Color_0_62"),
            OBFUSCATE("395_CollapseAdd_SeekBar_Rainbow Effect Speed_5_30"),        
            OBFUSCATE("CollapseAdd_Category_Other"),                   
            OBFUSCATE("127_CollapseAdd_CheckBox_No Speedup Stripes"),
            OBFUSCATE("128_CollapseAdd_CheckBox_Freeze Speedup Stripes"),
            OBFUSCATE("65_CollapseAdd_CheckBox_Camera Follow"),
            OBFUSCATE("66_CollapseAdd_CheckBox_Stop Camera"),
            OBFUSCATE("67_CollapseAdd_CheckBox_View Seeds Before Run"),
            OBFUSCATE("231_CollapseAdd_CheckBox_No Camera Shake"),
            OBFUSCATE("68_CollapseAdd_SeekBar_Camera Shake Duration_0_999"),
            OBFUSCATE("260_CollapseAdd_SeekBar_Camera Shake Power_0_500"),
            OBFUSCATE("119_CollapseAdd_SeekBar_Camera FOV_1_180"),
            OBFUSCATE("430_CollapseAdd_SeekBar_Camera Spin Duration_1_50"),
            OBFUSCATE("134_CollapseAdd_SeekBar_Background Distance_0_5000"),
            OBFUSCATE("289_CollapseAdd_SeekBar_Camera Tilt_-300_300"),
            OBFUSCATE("380_CollapseAdd_Button_Spawn Revive Effect"),
            OBFUSCATE("381_CollapseAdd_Button_Play Speed Stripes"),
            OBFUSCATE("382_CollapseAdd_Button_Stop Speed Stripes"),
            OBFUSCATE("CollapseAdd_Category_Particles"),
            OBFUSCATE("52_CollapseAdd_CheckBox_No Shadows"),
            OBFUSCATE("53_CollapseAdd_CheckBox_No Dizzy Stars Particles"),
            OBFUSCATE("54_CollapseAdd_CheckBox_No Hoverboard Crash Particles"),
            OBFUSCATE("55_CollapseAdd_CheckBox_No Dive Dirt Particles"),
            OBFUSCATE("56_CollapseAdd_CheckBox_No Bush Leaves Particles"),
            OBFUSCATE("57_CollapseAdd_CheckBox_No Hoverboard Grind Particles"),
            OBFUSCATE("58_CollapseAdd_CheckBox_No Jetpack Flight Particles"),
            OBFUSCATE("59_CollapseAdd_CheckBox_No Pogostick Flight Particles"),
            OBFUSCATE("60_CollapseAdd_CheckBox_No Score Boosters Particles"),
            OBFUSCATE("61_CollapseAdd_CheckBox_No Revive Effect"),
            OBFUSCATE("62_CollapseAdd_CheckBox_No Pickup Animation"),
            OBFUSCATE("CollapseAdd_Category_Roll Dirt Particles Customization"),
            OBFUSCATE("383_CollapseAdd_InputFloat_Roll Rock Size"),
            OBFUSCATE("384_CollapseAdd_InputFloat_Roll Dust Size"),
            OBFUSCATE("386_CollapseAdd_CheckBox_Enable Dust Color Customization"),
            OBFUSCATE("388_CollapseAdd_CheckBox_Enable Rainbow Dust Effect"),
            OBFUSCATE("387_CollapseAdd_SeekBar_Dust Color_0_62"),
            OBFUSCATE("389_CollapseAdd_SeekBar_Rainbow Effect Speed_5_30"),
            OBFUSCATE("CollapseAdd_Category_Leaves Particles Customization"),
            OBFUSCATE("385_CollapseAdd_InputFloat_Leaves Size"),
            OBFUSCATE("CollapseAdd_Category_Freeze"),
            OBFUSCATE("163_CollapseAdd_CheckBox_Freeze Dizzy Stars Particles"),
            OBFUSCATE("164_CollapseAdd_CheckBox_Freeze Bush Leaves Particles"),
            OBFUSCATE("165_CollapseAdd_CheckBox_Freeze Dive Dirt Particles"),
            OBFUSCATE("166_CollapseAdd_CheckBox_Freeze Hoverboard Grind Particles"),
            OBFUSCATE("167_CollapseAdd_CheckBox_Freeze All Particles"),
            OBFUSCATE("Collapse_Exploits"),
            OBFUSCATE("CollapseAdd_Category_Spinbot"),
            OBFUSCATE("210_CollapseAdd_CheckBox_Toggle Spinbot X"),
            OBFUSCATE("124_CollapseAdd_CheckBox_Toggle Spinbot Y"),
            OBFUSCATE("211_CollapseAdd_CheckBox_Toggle Spinbot Z"),
            OBFUSCATE("212_CollapseAdd_CheckBox_Toggle Crazy Spinbot"),
            OBFUSCATE("276_CollapseAdd_CheckBox_Lane Change Spinbot"),
            OBFUSCATE("425_CollapseAdd_SeekBar_Spinbot X Speed_1_100"),
            OBFUSCATE("426_CollapseAdd_SeekBar_Spinbot Y Speed_1_100"),
            OBFUSCATE("427_CollapseAdd_SeekBar_Spinbot Z Speed_1_100"),
            OBFUSCATE("CollapseAdd_Category_Timescale"),
            OBFUSCATE("277_CollapseAdd_InputFloat_Custom Timescale"),
            OBFUSCATE("604_CollapseAdd_CheckBox_Sync Audio With Timescale"),
            OBFUSCATE("507_CollapseAdd_CheckBox_Change Audio Speed"),
            OBFUSCATE("284_CollapseAdd_InputFloat_Audio Speedhack"),
            OBFUSCATE("70_RadioButton_CollapseAdd_Timescale Selector_OFF,0.75,0.5,0.4,0.25,0.2,0.1,0.05,1.5,2.0,2.5,3.0,5.0,10.0"),           
            OBFUSCATE("307_CollapseAdd_CheckBox_Frame Advance"),
            OBFUSCATE("315_CollapseAdd_SeekBar_How many frames?_1_10"),
            OBFUSCATE("308_CollapseAdd_Button_Forward Frame"),
            OBFUSCATE("CollapseAdd_Category_Hitboxes"),
            OBFUSCATE("71_CollapseAdd_CheckBox_NoClip"),
            OBFUSCATE("72_CollapseAdd_CheckBox_No Pickup"),
            OBFUSCATE("73_CollapseAdd_CheckBox_No Coins Pickup"),
            OBFUSCATE("74_CollapseAdd_CheckBox_No Letter Pickup"),
            OBFUSCATE("75_CollapseAdd_CheckBox_No Pogostick Pickup"), 
            OBFUSCATE("CollapseAdd_Category_Macrobot"),
            OBFUSCATE("397_CollapseAdd_Spinner_Macrobot Status:_Idle Mode,Record Mode,Playback Mode"),
            OBFUSCATE("700_CollapseAdd_Button_Save Recording"),
            OBFUSCATE("701_CollapseAdd_Button_Load Recording"),
            OBFUSCATE("702_CollapseAdd_Button_Clear Recording"),
            OBFUSCATE("CollapseAdd_Category_Overlay"),
            OBFUSCATE("600_CollapseAdd_CheckBox_Show Game FPS"),
            OBFUSCATE("601_RadioButton_CollapseAdd_Game FPS Anchor_Top Left,Top Center,Top Right,Center Left,Center,Center Right,Bottom Left,Bottom Center,Bottom Right"),
            OBFUSCATE("334_CollapseAdd_CheckBox_Show Swipe Counter"),
            OBFUSCATE("357_CollapseAdd_CheckBox_Show Swipe Per Second Counter"),
            OBFUSCATE("358_CollapseAdd_CheckBox_Combine Counter"),
            OBFUSCATE("514_RadioButton_CollapseAdd_Swipe Counter Anchor_Top Left,Top Center,Top Right,Center Left,Center,Center Right,Bottom Left,Bottom Center,Bottom Right"),
            OBFUSCATE("333_CollapseAdd_CheckBox_Show Current Seed"),
            OBFUSCATE("515_RadioButton_CollapseAdd_Current Seed Anchor_Top Left,Top Center,Top Right,Center Left,Center,Center Right,Bottom Left,Bottom Center,Bottom Right"),
            OBFUSCATE("338_CollapseAdd_CheckBox_Show Speedrun Timer"),
            OBFUSCATE("516_RadioButton_CollapseAdd_Speedrun Timer Anchor_Top Left,Top Center,Top Right,Center Left,Center,Center Right,Bottom Left,Bottom Center,Bottom Right"),
            OBFUSCATE("355_CollapseAdd_CheckBox_Show System Time"),
            OBFUSCATE("517_RadioButton_CollapseAdd_System Time Anchor_Top Left,Top Center,Top Right,Center Left,Center,Center Right,Bottom Left,Bottom Center,Bottom Right"),
            OBFUSCATE("398_CollapseAdd_CheckBox_Show Macrobot Info"),
            OBFUSCATE("518_RadioButton_CollapseAdd_Macrobot Info Anchor_Top Left,Top Center,Top Right,Center Left,Center,Center Right,Bottom Left,Bottom Center,Bottom Right"),
            OBFUSCATE("417_CollapseAdd_CheckBox_Show Player Debug Info"),
            OBFUSCATE("519_RadioButton_CollapseAdd_Player Debug Info Anchor_Top Left,Top Center,Top Right,Center Left,Center,Center Right,Bottom Left,Bottom Center,Bottom Right"),
            OBFUSCATE("602_CollapseAdd_CheckBox_Show Cheat Indicator"),
            OBFUSCATE("603_RadioButton_CollapseAdd_Cheat Indicator Anchor_Top Left,Top Center,Top Right,Center Left,Center,Center Right,Bottom Left,Bottom Center,Bottom Right"),
            OBFUSCATE("CollapseAdd_Category_Overlay Customization"),
            OBFUSCATE("400_CheckBox_CollapseAdd_Text Outline"),
            OBFUSCATE("520_CheckBox_CollapseAdd_Text Rainbow"),      
            OBFUSCATE("351_CollapseAdd_SeekBar_Text Color_0_8"),
            OBFUSCATE("521_CollapseAdd_SeekBar_Text Opacity_1_255"), 
            OBFUSCATE("522_CollapseAdd_SeekBar_Text Rainbow Speed_1_5"),
            OBFUSCATE("352_CollapseAdd_SeekBar_Text Size_25_100"), 
            OBFUSCATE("409_CollapseAdd_Spinner_CSSE Hands:_Off,Hand 1,Hand 2"),         
            OBFUSCATE("Collapse_Powerups"), 
            OBFUSCATE("86_CollapseAdd_SeekBar_Powerups Level_0_6"),     
            OBFUSCATE("253_CollapseAdd_CheckBox_Unlimited Powerup Time"),     
            OBFUSCATE("87_CollapseAdd_CheckBox_Hide Powerups List"),     
            OBFUSCATE("CollapseAdd_Category_Headstarts & Score Boosters"),
            OBFUSCATE("88_CollapseAdd_CheckBox_Hide Headstart Button"),
            OBFUSCATE("89_CollapseAdd_CheckBox_Hide Boosters Button"),
            OBFUSCATE("90_CollapseAdd_CheckBox_No Boosters Start Run"),
            OBFUSCATE("285_CollapseAdd_CheckBox_Remove Headstart & Score Booster Glow"),
            OBFUSCATE("CollapseAdd_Category_Powerup Spawner"),
            OBFUSCATE("278_CollapseAdd_CheckBox_Coins Rush"),
            OBFUSCATE("279_CollapseAdd_Spinner_Powerup_Hoverboard,Magnet,Jetpack,Super Sneakers,Double Score,Pogostick,Mystery Powerup"),
            OBFUSCATE("280_CollapseAdd_Button_Spawn Powerup"),
            OBFUSCATE("391_CollapseAdd_Spinner_Spawn Powerup - Double Tap_Hoverboard,Magnet,Jetpack,Super Sneakers,Double Score,Pogostick,Mystery Powerup"),
            OBFUSCATE("CollapseAdd_Category_Golden Start"),
            OBFUSCATE("281_CollapseAdd_Spinner_Golden Start_OFF,With Jetpack,Without Jetpack"),
            OBFUSCATE("CollapseAdd_Category_Hoverboard Power Disabler"),
            OBFUSCATE("200_CollapseAdd_CheckBox_Disable Teleportation Effect"),
            OBFUSCATE("201_CollapseAdd_CheckBox_Disable Glider/Smooth Drift Power"),
            OBFUSCATE("202_CollapseAdd_CheckBox_Disable Lowrider Power"),
            OBFUSCATE("203_CollapseAdd_CheckBox_Disable Speedup Power"),
            OBFUSCATE("CollapseAdd_Category_Hoverboard"),
            OBFUSCATE("91_CollapseAdd_CheckBox_Invisible Hoverboard"),
            OBFUSCATE("92_CollapseAdd_CheckBox_Invisible Hoverboard V2"),
            OBFUSCATE("133_CollapseAdd_CheckBox_Invisible Hoverboard V3 (!)"),
            OBFUSCATE("93_CollapseAdd_CheckBox_No Hoverboard Double Tap"),
            OBFUSCATE("254_CollapseAdd_CheckBox_No Hoverboard Cooldown"),
            OBFUSCATE("CollapseAdd_Category_Super Sneakers"),
            OBFUSCATE("94_CollapseAdd_CheckBox_Invisible Super Sneakers"),
            OBFUSCATE("95_CollapseAdd_CheckBox_Invisible Super Sneakers V2"),
            OBFUSCATE("283_CollapseAdd_CheckBox_Remove Super Sneakers Animations"),
            OBFUSCATE("CollapseAdd_Category_Jetpack"),
            OBFUSCATE("96_CollapseAdd_CheckBox_Unlimited Jetpack Time"),
            OBFUSCATE("97_CollapseAdd_CheckBox_Invisible Jetpack"),
            OBFUSCATE("98_CollapseAdd_CheckBox_Invisible Jetpack V2"),
            OBFUSCATE("173_CollapseAdd_CheckBox_Remove Jetpack Coins"),
            OBFUSCATE("213_CollapseAdd_SeekBar_Jetpack Speed_0_2000"),
            OBFUSCATE("316_CollapseAdd_SeekBar_Jetpack Height_0_2000"),
            OBFUSCATE("317_CollapseAdd_SeekBar_Jetpack Height Adjustment Time_0_500"),
            OBFUSCATE("318_CollapseAdd_SeekBar_Z Start Position_0_2000"),
            OBFUSCATE("319_CollapseAdd_SeekBar_Coin Y Position_0_2000"),
            OBFUSCATE("320_CollapseAdd_SeekBar_Distance Between Coins_0_2000"),
            OBFUSCATE("321_CollapseAdd_SeekBar_Coins Between Path Nodes_0_3"),          
            OBFUSCATE("CollapseAdd_Category_Pogostick"),
            OBFUSCATE("99_CollapseAdd_CheckBox_Invisible Pogostick"),
            OBFUSCATE("100_CollapseAdd_CheckBox_Invisible Pogostick V2"),
            OBFUSCATE("131_CollapseAdd_CheckBox_Remove Pogostick Coins"),
            OBFUSCATE("298_CollapseAdd_SeekBar_Jump Height_0_2000"),
            OBFUSCATE("299_CollapseAdd_SeekBar_Jump Distance_0_2000"),
            OBFUSCATE("300_CollapseAdd_SeekBar_Jump Apex Time_0_2000"),
            OBFUSCATE("301_CollapseAdd_SeekBar_Coins Rows_0_500"),
            OBFUSCATE("302_CollapseAdd_SeekBar_Z Start_0_2000"),
            OBFUSCATE("303_CollapseAdd_SeekBar_Z End_0_2000"),
            OBFUSCATE("304_CollapseAdd_SeekBar_Y Offset_0_2000"),
            OBFUSCATE("CollapseAdd_Category_Magnet"),
            OBFUSCATE("101_CollapseAdd_CheckBox_Invisible Magnet"),
            OBFUSCATE("102_CollapseAdd_CheckBox_Invisible Magnet V2"),
            OBFUSCATE("103_CollapseAdd_CheckBox_No Magnet Effect"),
            OBFUSCATE("CollapseAdd_Category_Powerup Disabler"),
            OBFUSCATE("193_CollapseAdd_CheckBox_Disable Magnet"),
            OBFUSCATE("194_CollapseAdd_CheckBox_Disable Jetpack"),
            OBFUSCATE("195_CollapseAdd_CheckBox_Disable Super Sneakers"),
            OBFUSCATE("196_CollapseAdd_CheckBox_Disable Double Score"),
            OBFUSCATE("197_CollapseAdd_CheckBox_Disable Mystery Powerup"),
            OBFUSCATE("198_CollapseAdd_CheckBox_Disable Pogostick"),
            OBFUSCATE("Collapse_Policeman"),
            OBFUSCATE("104_CollapseAdd_CheckBox_Invisible Policeman"),
            OBFUSCATE("105_CollapseAdd_CheckBox_Freeze Policeman"),
            OBFUSCATE("106_CollapseAdd_CheckBox_Chase Policeman"),
            OBFUSCATE("209_CollapseAdd_CheckBox_0 Delay Reaction"),
            OBFUSCATE("261_CollapseAdd_CheckBox_Play As Policeman"),
            OBFUSCATE("CollapseAdd_Category_Spinbot"),
            OBFUSCATE("235_CollapseAdd_CheckBox_Toggle Spinbot X"),
            OBFUSCATE("236_CollapseAdd_CheckBox_Toggle Spinbot Y"),
            OBFUSCATE("237_CollapseAdd_CheckBox_Toggle Spinbot Z"),
            OBFUSCATE("238_CollapseAdd_CheckBox_Toggle Crazy Spinbot"),
            OBFUSCATE("500_CollapseAdd_SeekBar_Spinbot X Speed_1_100"),
            OBFUSCATE("501_CollapseAdd_SeekBar_Spinbot Y Speed_1_100"),
            OBFUSCATE("502_CollapseAdd_SeekBar_Spinbot Z Speed_1_100"),
            OBFUSCATE("CollapseAdd_Category_Transformation"),
            OBFUSCATE("232_CollapseAdd_SeekBar_Policeman Size X_0_13"),
            OBFUSCATE("233_CollapseAdd_SeekBar_Policeman Size Y_0_13"),
            OBFUSCATE("234_CollapseAdd_SeekBar_Policeman Size Z_0_13"),
            OBFUSCATE("343_CollapseAdd_CheckBox_Enable Custom Rotation"),     
            OBFUSCATE("344_CollapseAdd_SeekBar_X Rotation_0_360"),
            OBFUSCATE("345_CollapseAdd_SeekBar_Y Rotation_0_360"),
            OBFUSCATE("346_CollapseAdd_SeekBar_Z Rotation_0_360"),
            OBFUSCATE("CollapseAdd_Category_Miscellaneous"),   
            OBFUSCATE("421_CollapseAdd_InputFloat_Police Animation Speed"),
            OBFUSCATE("422_CollapseAdd_InputFloat_Dog Animation Speed"),
            OBFUSCATE("Collapse_Challenge"),
            OBFUSCATE("110_CollapseAdd_CheckBox_No Jump Challenge"),
            OBFUSCATE("111_CollapseAdd_CheckBox_No Roll Challenge"),
            OBFUSCATE("112_CollapseAdd_CheckBox_One Lane Challenge"),           
            OBFUSCATE("356_CollapseAdd_CheckBox_Game Speedup Every Seconds"),        
            OBFUSCATE("373_CollapseAdd_CheckBox_Game Speedup Every Coin Pickup"),              
            OBFUSCATE("375_CollapseAdd_CheckBox_Speed Mania"),      
            OBFUSCATE("CollapseAdd_Category_Chaos Mode"),
            OBFUSCATE("401_CollapseAdd_CheckBox_Mirrored Controls"),     
            OBFUSCATE("402_CollapseAdd_CheckBox_Random Movement Every 3 Seconds"),     
            OBFUSCATE("ModelViewer"),
            OBFUSCATE("-200_Button_Texture Painter"),
    };
    int Total_Feature = (sizeof features / sizeof features[0]);
    ret = (jobjectArray)
            env->NewObjectArray(Total_Feature, env->FindClass(OBFUSCATE("java/lang/String")),
                                env->NewStringUTF(""));
    for (int i = 0; i < Total_Feature; i++)
        env->SetObjectArrayElement(ret, i, env->NewStringUTF(features[i]));
    pthread_t ptid;
    return (ret);
}
extern "C"
JNIEXPORT void JNICALL
Java_meina_ai_modmenu_Preferences_Changes(JNIEnv *env, jclass clazz, jobject obj,
                                        jint featNum, jstring featName, jint value, jfloat value2, 
                                        jboolean boolean, jstring str) {
        switch (featNum) {       
        case 0:
             switch (value) {
                case 0:
                    setShader("_OFF");
                    break;
                case 1:
                    setShader("hlslcc_mtx4x4unity_MatrixInvV[0]");
                    break;
                case 2:
                    setShader("_Displacement");
                    break;
                case 3:
                    setShader("_MaskTex");
                    break;
                case 4:
                    setShader("_BGDistanceFromPlayer");
                    break;    
                case 5:
                    setShader("_ClipRect");
                    break;                    
                case 6:
                    setShader("_MainTex");
                    break;
                    }
            break;
        case 600:
            ShowFPS = boolean;
            break;
        case 1:
        chams = !chams;
        if (chams) {
        SetWallhack(false);
        } else {
        SetWallhack(true);
        }
        break;
        case 2:
        shading = !shading;
        if (shading) {
        SetWallhackS(false);
        } else {
        SetWallhackS(true);
        }
        break;
        case 3:
        wireframe = !wireframe;
        if (wireframe) {
        SetWallhackW(false);  
        } else {
        SetWallhackW(true);  
        }
        break;  
        case 4:
        glow = !glow;
        if (glow) {
        SetWallhackG(false);
        } else {
        SetWallhackG(true);
        }
        break;   
        case 5:
        outline = !outline;
        if (outline) {
        SetWallhackO(false); 
        } else {
        SetWallhackO(true);
        }
        break;   
        case 6:
        rainbow = !rainbow;
        if (rainbow) {
        SetRainbow(false);
        } else {
        SetRainbow(true);
        }
        break;    
        case 7:
        SetW(value);
        break;        
        case 8:
        SetR(value);
        break;
        case 9:
        SetG(value);
        break;
        case 10:
        SetB(value);
        break;
        case 12:
        IsRemoveAllPowerupsAndCoins = boolean;
        break;
        case 13:
        NoPickupDespawn = boolean;
        break;
        case 14:
        NoPickupRotation = boolean;
        break;
        case 15:
        InvisibleTrack = boolean;
        break;
        case 117:
        RemoveCityModels = boolean;
        break;
        case 286:
        DestroyTheMap = boolean;
        break;
        case 258:
        Underground = boolean;
        break;
        case 16:
        PickupRotationSpeed = value;
        break;
        case 259:
        PickupRotationOffset = value;
        break;
        case 251:
        CoinLengthSlider = value;
        break;
        case 335:
        if (value >= 0 && value <= 8)
            isLocalPickupSizeX = (float)(0.1f * (value + 1));
        else if (value >= 9 && value <= 13)
            isLocalPickupSizeX = (float)(value - 8);
        break;
        case 336:
        if (value >= 0 && value <= 8)
            isLocalPickupSizeY = (float)(0.1f * (value + 1));
        else if (value >= 9 && value <= 13)
            isLocalPickupSizeY = (float)(value - 8);
        break;
        case 337:
        if (value >= 0 && value <= 8)
            isLocalPickupSizeZ = (float)(0.1f * (value + 1));
        else if (value >= 9 && value <= 13)
            isLocalPickupSizeZ = (float)(value - 8);
        break;
        case 347:
        AllowTrainRotation = boolean;
        if (!AllowTrainRotation) {
        RTrainX = 0.0f;
        RTrainY = 0.0f;
        RTrainZ = 0.0f;
        }          
        break;
        case 348:
        RTrainY = value;
        break;
        case 349:
        RTrainZ = value;
        break;
        case 350:
        RTrainX = value;
        break;
        case 239:
        if (value >= 0 && value <= 8)
            isLocalTrainSizeX = (float)(0.1f * (value + 1));
        else if (value >= 9 && value <= 13)
            isLocalTrainSizeX = (float)(value - 8);
        break;
        case 240:
        if (value >= 0 && value <= 8)
            isLocalTrainSizeY = (float)(0.1f * (value + 1));
        else if (value >= 9 && value <= 13)
            isLocalTrainSizeY = (float)(value - 8);
        break;
        case 241:
        if (value >= 0 && value <= 8)
            isLocalTrainSizeZ = (float)(0.1f * (value + 1));
        else if (value >= 9 && value <= 13)
            isLocalTrainSizeZ = (float)(value - 8);
        break;
        case 242:
        IsSpinbotTrainX = boolean;
        break;
        case 243:
        IsSpinbotTrainY = boolean;
        break;
        case 244:
        IsSpinbotTrainZ = boolean;
        break;
        case 245:
        IsSpinbotTrainCrazy = boolean;
        break;
        case 503:
        SpinbotTrainX = value;
        break;
        case 504:
        SpinbotTrainY = value;
        break;
        case 505:
        SpinbotTrainZ = value;
        break;
        case 37:
        TrainSpeedSlider = value;
        break;
        case 38:
        StopMovingTrain = boolean;
        break;
        case 11:
        SetSeedsInput = value;
        break;
        case 407:
        switch (value) {
            case 0:  SelectedCity = CITY_MARRAKESH; break;
            case 1:  SelectedCity = CITY_SEOUL; break;
            case 2:  SelectedCity = CITY_AMSTERDAM; break;
            case 3:  SelectedCity = CITY_BARCELONA; break;
            case 4:  SelectedCity = CITY_BERLIN; break;
            case 5:  SelectedCity = CITY_COPENHAGEN; break;
            case 6:  SelectedCity = CITY_COPENHAGEN_VIKING; break;
            case 7:  SelectedCity = CITY_COPENHAGEN_SUPERRUNNER; break;
            case 8:  SelectedCity = CITY_MONACO; break;
            case 9:  SelectedCity = CITY_ZURICH; break;
            case 10: SelectedCity = CITY_MIAMI; break;
            case 11: SelectedCity = CITY_MOSCOW; break;
            case 12: SelectedCity = CITY_RIO; break;
            case 13: SelectedCity = CITY_SAN_FRANCISCO; break;
            case 14: SelectedCity = CITY_SYDNEY; break;
            case 15: SelectedCity = CITY_THE_NORTH_POLE; break;
            case 16: SelectedCity = CITY_TOKYO; break;
            case 17: SelectedCity = CITY_BALI; break;
            case 18: SelectedCity = CITY_ARABIA; break;
            case 19: SelectedCity = CITY_BANGKOK; break;
            case 20: SelectedCity = CITY_BUENOS_AIRES; break;
            case 21: SelectedCity = CITY_CAIRO; break;
            case 22: SelectedCity = CITY_CHICAGO; break;
            case 23: SelectedCity = CITY_HAWAII; break;
            case 24: SelectedCity = CITY_HONG_KONG; break;
            case 25: SelectedCity = CITY_ICELAND; break;
            case 26: SelectedCity = CITY_PERU; break;
            case 27: SelectedCity = CITY_BEIJING; break;
            case 28: SelectedCity = CITY_HOUSTON; break;
            case 29: SelectedCity = CITY_ST_PETERSBURG; break;
            case 30: SelectedCity = CITY_EDINBURGH; break;
            case 31: SelectedCity = CITY_LITTLE_ROCK; break;
            case 32: SelectedCity = CITY_MIAMI_NFL; break;
            case 33: SelectedCity = CITY_CAMBRIDGE_HALLOWEEN; break;
            case 34: SelectedCity = CITY_SEATTLE; break;
            case 35: SelectedCity = CITY_SPACE_STATION; break;
            case 36: SelectedCity = CITY_JOURNEY_TO_THE_EAST; break;
            case 37: SelectedCity = CITY_OXFORD; break;
            case 38: SelectedCity = CITY_MUMBAI; break;
            case 39: SelectedCity = CITY_NEW_YORK; break;
            case 40: SelectedCity = CITY_NEW_YORK_PLAY2PLANT; break;
            case 41: SelectedCity = CITY_PARIS; break;
            case 42: SelectedCity = CITY_CHANGAN; break;
            case 43: SelectedCity = CITY_VENICE_BEACH; break;
            case 44: SelectedCity = CITY_LAS_VEGAS; break;
            case 45: SelectedCity = CITY_MEXICO_CITY; break;
            case 46: SelectedCity = CITY_VANCOUVER_SPRING; break;
            case 47: SelectedCity = CITY_VANCOUVER_AUTUMN; break;
            case 48: SelectedCity = CITY_LUNAR_NEW_YEAR; break;
            case 49: SelectedCity = CITY_SUBWAY_CITY; break;
            case 50: SelectedCity = CITY_GREECE; break;
            case 51: SelectedCity = CITY_SHENZHEN; break;
            default: SelectedCity = CITY_MEXICO_CITY; break;
        }
        break;
        case 378:
        IsChangeCity = true;
        break;
        case 408:
        RandomCityOnDeath = boolean;
        break;
        case 17:
        InfiniteJumps = boolean;
        break;
        case 18:
        IsStumble = boolean;
        break;
        case 19:
        NoBoundaryLimit = boolean;
        break;
        case 20:
        IsApplyGravity = boolean;
        break;
        case 151:
        DisableBoundaryImpact = boolean;
        break;
        case 130:
        ClipIntoTrains = boolean;
        break;
        case 132:
        DirtTrailGlitch = boolean;
        break;
        case 22:
        switch(value) {
            case 0:
            melValue = 0;
            break;
            case 1:
            melValue = 1;
            break;
            case 2:
            melValue = 2;
            break;
            default:
            melValue = 0;
            break;
        }
        break;    
        case 310:
        InvisiblePlayer = boolean;
        break;
        case 23:
        FreezePlayer = boolean;
        break;
        case 24:
        FreezeAnimations = boolean;
        break;
        case 25:
        NoAnimations = boolean;
        break;
        case 26:
        NoAnimationRandomness = boolean;
        break;
        case 27:
        IsApplyOverride = boolean;
        break;
        case 28:
        NoStartRunTransition = boolean;
        break;
        case 29:
        NoCharacterRotation = boolean;
        break;
        case 30:
        InstantLaneChange = boolean;
        break;
        case 170:
        NoPlayerIncreaseSpeed = boolean;
        break;
        case 31:
        PlayerFinalTargetSpeed = value;
        break;
        case 250:
        PlayerDizzyStarsHeight = value;
        break;
        case 249:
        PlayerStartRunTransition = value;
        break;
        case 255:
        PlayerPickupRange = value;
        break;
        case 396:
        PlayerCoyoteTime = value;
        break; 
        case 32:
        PlayerJumpHeight = value;
        break;
        case 116:
        PlayerJumpLimit = value;
        break;
        case 33:
        PlayerAirJumpHeight = value;
        break;
        case 34:
        PlayerJumpDiveVelocityY = value;
        break;
        case 35:
        LaneChangeSpeed = value;
        break;
        case 36:
        SetScoreInput = value;    
        break;
        case 171:
        PlayerColliderHeight = value;
        break;
        case 205:
        PlayerGravity = value;
        break;
        case 403:
        SelfElimation = true;
        break;
        case 271:
            switch (value) {   
                case 0:
                    LaneChangeSpeedFast = (float) 0.27;
                    break;
                case 1:
                    LaneChangeSpeedFast = (float) 0.1;
                    break;
                case 2:
                    LaneChangeSpeedFast = (float) 0.15;
                    break;
                case 3:
                    LaneChangeSpeedFast = (float) 0.2;
                    break;                
                }
        break;
        case 142:
            switch (value) {   
                case 0:
                    isLocalPlayerSizeX = (float) 0.1;
                    break;
                case 1:
                    isLocalPlayerSizeX = (float) 0.2;
                    break;
                case 2:
                    isLocalPlayerSizeX = (float) 0.3;
                    break;
                case 3:
                    isLocalPlayerSizeX = (float) 0.4;
                    break;
                case 4:
                    isLocalPlayerSizeX = (float) 0.5;
                    break;
                case 5:
                    isLocalPlayerSizeX = (float) 0.6;
                    break;
                case 6:
                    isLocalPlayerSizeX = (float) 0.7;
                    break;     
                case 7:
                    isLocalPlayerSizeX = (float) 0.8;
                    break;
                case 8:
                    isLocalPlayerSizeX = (float) 0.9;
                    break;
                case 9:
                    isLocalPlayerSizeX = (float) 1;
                    break;
                case 10:
                    isLocalPlayerSizeX = (float) 2;
                    break;
                case 11:
                    isLocalPlayerSizeX = (float) 3;
                    break;
                case 12:
                    isLocalPlayerSizeX = (float) 4;
                    break;
                case 13:
                    isLocalPlayerSizeX = (float) 5;
                    break;
            }
            break;
        case 143:
        switch (value) {   
            case 0:
                isLocalPlayerSizeY = (float) 0.1;
                break;
            case 1:
                isLocalPlayerSizeY = (float) 0.2;
                break;
            case 2:
                isLocalPlayerSizeY = (float) 0.3;
                break;
            case 3:
                isLocalPlayerSizeY = (float) 0.4;
                break;
            case 4:
                isLocalPlayerSizeY = (float) 0.5;
                break;
            case 5:
                isLocalPlayerSizeY = (float) 0.6;
                break;
            case 6:
                isLocalPlayerSizeY = (float) 0.7;
                break;     
            case 7:
                isLocalPlayerSizeY = (float) 0.8;
                break;
            case 8:
                isLocalPlayerSizeY = (float) 0.9;
                break;
            case 9:
                isLocalPlayerSizeY = (float) 1;
                break;
            case 10:
                isLocalPlayerSizeY = (float) 2;
                break;
            case 11:
                isLocalPlayerSizeY = (float) 3;
                break;
            case 12:
                isLocalPlayerSizeY = (float) 4;
                break;
            case 13:
                isLocalPlayerSizeY = (float) 5;
                break;
        }
        break;
        case 144:
        switch (value) {   
            case 0:
                isLocalPlayerSizeZ = (float) 0.1;
                break;
            case 1:
                isLocalPlayerSizeZ = (float) 0.2;
                break;
            case 2:
                isLocalPlayerSizeZ = (float) 0.3;
                break;
            case 3:
                isLocalPlayerSizeZ = (float) 0.4;
                break;
            case 4:
                isLocalPlayerSizeZ = (float) 0.5;
                break;
            case 5:
                isLocalPlayerSizeZ = (float) 0.6;
                break;
            case 6:
                isLocalPlayerSizeZ = (float) 0.7;
                break;     
            case 7:
                isLocalPlayerSizeZ = (float) 0.8;
                break;
            case 8:
                isLocalPlayerSizeZ = (float) 0.9;
                break;
            case 9:
                isLocalPlayerSizeZ = (float) 1;
                break;
            case 10:
                isLocalPlayerSizeZ = (float) 2;
                break;
            case 11:
                isLocalPlayerSizeZ = (float) 3;
                break;
            case 12:
                isLocalPlayerSizeZ = (float) 4;
                break;
            case 13:
                isLocalPlayerSizeZ = (float) 5;
                break;
        }
        break;
        case 339:
            PlayerRotation = boolean;
            if (!PlayerRotation) {
            RPlayerX = 0.0f;
            RPlayerY = 0.0f;
            RPlayerZ = 0.0f;
            }
        break;
        case 340:
        RPlayerY = value;
        break;
        case 341:
        RPlayerZ = value;
        break;
        case 342:
        RPlayerX = value;
        break;
        case 410:
        TeleportToPositionOnNewRun = boolean;
        break;
        case 411:
        PlayerPosXInput = value2;
        break;
        case 412:
        PlayerPosYInput = value2;
        break;
        case 413:
        PlayerPosZInput = value2;
        break;
        case 414:
        TeleportToPostionQuick = true;
        break;
        case 390:
        EnableKeyboardSupport = boolean;
        break;
        case 376:
        AnimationSpeedValue = value2;
        break;
        case 247:
        AutoJump = boolean;
        break;
        case 248:
        AutoDive = boolean;
        break;
        case 291:
        AutoRight = boolean;
        break;
        case 292:
        AutoLeft = boolean;
        break;
        case 523:
        SmartAutoDodge = boolean;
        break;
        case 332:
        NoLaneChangeDelay = boolean;
        break;
        case 264:
        Teleport500m = !Teleport500m;
        break;
        case 265:
        TeleportBoundaryLeft = !TeleportBoundaryLeft;
        break;
        case 266:
        TeleportBoundaryRight = !TeleportBoundaryRight;
        break;
        case 267:
        TeleportBetweenLeft = !TeleportBetweenLeft;
        break;
        case 268:
        TeleportBetweenRight = !TeleportBetweenRight;
        break;
        case 290:
        switch (value) {   
            case 0:
                DestinationBonus = (float) 5000;
                break;
            case 1:
                DestinationBonus = (float) 10000;
                break;
            case 2:
                DestinationBonus = (float) 15000;
                break;
            case 3:
                DestinationBonus = (float) 20000;
                break;
        }
        break;
        case 39:
        GodModeV1 = boolean;
        break;
        case 40:
        GodModeV2 = boolean;
        break;
        case 41:
        GodModeV3 = boolean;
        break;
        case 42:
        GodModeV4 = boolean;
        break;
        case 252:
        GodModeV5 = boolean;
        break;
        case 43:
        UnlimitedEverything = boolean;
        break;
        case 369: 
        switch (value) {
        case 0: 
        SetCurrencySelectedType = 1; 
        break;
        case 1: 
        SetCurrencySelectedType = 2; 
        break;
        case 2: 
        SetCurrencySelectedType = 3; 
        break;
        case 3: 
        SetCurrencySelectedType = 4; 
        break;
        case 4: 
        SetCurrencySelectedType = 5;
        break;
        case 5: 
        SetCurrencySelectedType = 6;
        break;
        case 6: 
        SetCurrencySelectedType = 20; 
        break;
        case 7: 
        SetCurrencySelectedType = 21; 
        break;
        case 8: 
        SetCurrencySelectedType = 22; 
        break;
        case 9: 
        SetCurrencySelectedType = 23; 
        break;
        case 10: 
        SetCurrencySelectedType = 24; 
        break;
        }
        break;
        case 370:
        SetCurrencyValue = value;
        break;
        case 371:
        IsSetCurrencyValue = true;
        break;
        case 44:
        UnlockAllCharactersAndSkins = boolean;
        break;
        case 45:
        FreeShopping = boolean;
        break;
        case 46:
        UnlockAllAchievements = boolean;
        break;
        case 372:
        PurchasedShop = boolean;
        break;
        case 207:
        BreakTheTopRun = boolean;
        break;
        case 126:
        Always0Coins = boolean;
        break;
        case 272:
        FreeAllProducts = boolean;
        break;
        case 273:
        DoubleCoins = boolean;
        break;
        case 146:
        EndRunCoins = value;
        break;
        case 379:
        InstantLetterPickupButton = true;
        break;
        case 123:
        setfpsvalue = value;
        break;
        case 136:
        IsIncreaseCost = boolean;
        break;
        case 47:
        IsOnRevivedWithCurrency = boolean;
        break;
        case 48:
        UnlimitedReviveTime = boolean;
        break;
        case 113:
        InstantLeave = boolean;
        break;
        case 405:
        FastReset = boolean;
        break;    
        case 424:
        CoinInstantLeave = boolean;
        break; 
        case 49:
        IsReviveWithKeys = boolean;
        break; 
        case 287:
        IsNoDelayDismiss = boolean;
        break;
        case 288:
        IsGetReviveCost = boolean;
        break; 
        case 145:
        SetReviveCostInput = value;    
        break;
        case 404:
        ReviveTime = value;
        break;
        case 199:
        IsPauseButtonClicked = boolean;
        break;
        case 50:
        IsGetCountdownTime = boolean;
        break;
        case 51:
        CountdownTime = value;
        break;    
        case 215: 
        IsChangePlayerName = boolean;
        break;
        case 216:
        PlayerNameInput = CreateIl2cppString(env->GetStringUTFChars(str, 0));;
        break;
        case 219:
        IsChangeHoverboardName = boolean;
        break;
        case 220:
        HoverboardNameInput = CreateIl2cppString(env->GetStringUTFChars(str, 0));;
        break;
        case 221:
        IsChangeCityName = boolean;
        break;
        case 222:
        CityNameInput = CreateIl2cppString(env->GetStringUTFChars(str, 0));;
        break;
        case 223:
        IsChangeMissionDescription = boolean;
        break;
        case 224:
        MissionDescriptionInput = CreateIl2cppString(env->GetStringUTFChars(str, 0));;
        break;
        case 225:
        IsChangeAchievementHeader = boolean;
        break;
        case 226:
        AchievementHeaderInput = CreateIl2cppString(env->GetStringUTFChars(str, 0));;
        break;
        case 227:
        IsChangeAchievementDescription = boolean;
        break;
        case 228:
        AchievementDescriptionInput = CreateIl2cppString(env->GetStringUTFChars(str, 0));;
        break;
        case 229:
        IsChangeWordHunt = boolean;
        break;
        case 230:
        WordHuntInput = CreateIl2cppString(env->GetStringUTFChars(str, 0));;
        break;
        case 353: 
        IsChangeUsername = boolean;
        break;
        case 354:
        UsernameInput = CreateIl2cppString(env->GetStringUTFChars(str, 0));;
        break;
        case 406:
        ResponsiveGUI = boolean;
        break;
        case 129:
        HideGUISwitch = boolean;
        break;
        case 107:
        IsPrepareBackgroundForView = boolean;
        break;
        case 108:
        IsShow = boolean;
        break;
        case 109:
        IsOnPopulateMesh = boolean;
        break;
        case 115:
        Isset_Visible = boolean;
        break;
        case 79:
        IsHandleOnStumble = boolean;
        break;
        case 80:
        IsHandleOnChangeTrack = boolean;
        break;
        case 81:
        IsOnCoinPickedUp = boolean;
        break;
        case 82:
        IsOnNonCoinPickupPickedUp = boolean;
        break;
        case 83:
        IsOnHeadstartEngagedOrIncreased = boolean;
        break;
        case 84:
        IsOnScoreBoosterAdded = boolean;
        break;
        case 206:
        IsPlayAudio = boolean;
        break;
        case 85:
        IsSetMusicFilters = boolean;
        break;
        case 364:
        IsFastMysteryBoxOpen = boolean;
        break;
        case 270:
        IsIsActiveSetCompletedAndClaimed = boolean;
        break;
        case 174:
        IsIsValidWithAds = boolean;
        break;
        case 269:
        MissionSetInput = value;
        break;
        case 328:
        CameraSpinbotX = boolean;
        if (!CameraSpinbotX) {
        RCamX = 0;
        }
        break;
        case 329:
        CameraSpinbotZ = boolean;
        if (!CameraSpinbotZ) {
        RCamY = 0;
        }
        break;
        case 330:
        CameraSpinbotY = boolean;
        if (!CameraSpinbotY) {
        RCamZ = 0;
        }
        break;
        case 331:
        CameraSpinbotSpeed = value;
        break;
        case 326: 
        {
            int mode = value; 
            CameraRotation = (mode != 0);
            EnableCamPos   = (mode != 0);
            switch (mode)
            {
                default:
                case 0:
                    RCamY = 0;
                    RCamZ = 0;
                    CameraPosXSlider = 0;
                    CameraPosYSlider = 0;
                    CameraPosZSlider = 0;
                    break;
                case 1:
                    RCamY = 270;
                    RCamZ = 0;
                    CameraPosXSlider = 90;
                    CameraPosYSlider = 20;
                    CameraPosZSlider = -165;
                    break;
                case 2:
                    RCamY = 90;
                    RCamZ = 0;
                    CameraPosXSlider = -90;
                    CameraPosYSlider = 20;
                    CameraPosZSlider = -165;
                    break;
            }
        }
        break;
        case 309:
        firstPerson = boolean;
        break;
        case 311:
        CameraRotation = boolean;
        break;
        case 312:
        RCamX = value;
        break;
        case 313:
        RCamY = value;
        break;
        case 314:
        RCamZ = value;
        break;
        case 419:
        IsDeferredShading = boolean;
        break;
        case 322:
        EnableCamPos = boolean;
        break;
        case 323:
        CameraPosXSlider = value;
        break;
        case 324:
        CameraPosYSlider = value;
        break;
        case 325:
        CameraPosZSlider = value;
        break;
        case 162:
        CurvedCamera = boolean;
        break;
        case 168:
        CurveX = (float)value * 0.0005f;
        break;    
        case 430:
        CameraSpinDurationSlider = (float)value / 10.0f;
        break;
        case 169:
        CurveY = (float)value * 0.0005f;
        break;
        case 360:
        AutoBendSwitch = boolean;
        break;
        case 361:
        if (value >= 0 && value <= 9) {
            AutoBendStrength = (value + 1) * 0.00001f;   
        }
        else if (value == 10) {
            AutoBendStrength = 0.0001f;
        }
        else if (value >= 11 && value <= 19) {
            AutoBendStrength = (value - 9) * 0.0001f;    
        }
        else if (value == 20) {
            AutoBendStrength = 0.0020f;
        }
        else if (value >= 21 && value <= 29) {
            AutoBendStrength = (value - 20) * 0.01f;     
        }
        else if (value == 30) {
            AutoBendStrength = 0.2f;
        }
        break;
        case 362:
        if (value >= 0 && value <= 9) {
            AutoBendSpeed = (value + 1) * 0.0001f;   
        }
        else if (value == 10) {
            AutoBendSpeed = 0.0020f;
        }
        else if (value >= 11 && value <= 19) {
            AutoBendSpeed = (value - 10) * 0.01f;    
        }
        else if (value >= 20 && value <= 25) {
            AutoBendSpeed = (value - 19) * 0.1f;     
        }
        break;
        case 365:
        BHopStrafing = boolean;
        break;
        case 366:
        BHopStrength = value;
        break;
        case 367:
        if (value >= 0 && value <= 9) {
            BHopSpeed = (value + 1) * 0.0001f;   
        }
        else if (value == 10) {
            BHopSpeed = 0.0020f;
        }
        else if (value == 11) {
            BHopSpeed = 0.011f;
        }
        else if (value >= 12 && value <= 20) {
            BHopSpeed = (value - 10) * 0.01f;    
        }
        else if (value >= 21 && value <= 26) {
            BHopSpeed = (value - 20) * 0.1f;     
        }
        break;
        case 256:
        orthographic = boolean;
        break;
        case 257:
        orthographicsize = value;
        break;
        case 274:
        nearClip = value;
        break;
        case 275:
        farClip = value;
        break;
        case 296:
        switch (value) {     
        case -20:
            AspectSlider = (float)-2.0;
            break;
        case -19:
            AspectSlider = (float)-1.9;
            break;    
        case -18:
            AspectSlider = (float)-1.8;
            break;    
        case -17:
            AspectSlider = (float)-1.7;
            break;    
        case -16:
            AspectSlider = (float)-1.6;
            break;    
        case -15:
            AspectSlider = (float)-1.5;
            break;    
        case -14:
            AspectSlider = (float)-1.4;
            break;    
        case -13:
            AspectSlider = (float)-1.3;
            break;    
        case -12:
            AspectSlider = (float)-1.2;
            break;    
        case -11:
            AspectSlider = (float)-1.1;
            break;    
        case -10:     
            AspectSlider = (float) -1;
            break;    
        case -9:     
            AspectSlider = (float) -0.9;
            break;    
        case -8:     
            AspectSlider = (float) -0.8;
            break;    
        case -7:     
            AspectSlider = (float) -0.7;
            break;    
        case -6:     
            AspectSlider = (float) -0.6;
            break;    
        case -5:     
            AspectSlider = (float) -0.5;
            break;    
        case -4:     
            AspectSlider = (float) -0.4;
            break;    
        case -3:     
            AspectSlider = (float) -0.3;
            break;    
        case -2:     
            AspectSlider = (float) -0.2;
            break;    
        case -1:     
            AspectSlider = (float) -0.1;
            break;      
        case 0:
            AspectSlider = (float) 0;
            break;
        case 1:
            AspectSlider = (float) 0.1;
            break;
        case 2:
            AspectSlider = (float) 0.2;
            break;
        case 3:
            AspectSlider = (float) 0.3;
            break;
        case 4:
            AspectSlider = (float) 0.4;
            break;
        case 5:
            AspectSlider = (float) 0.5;
            break;
        case 6:
            AspectSlider = (float) 0.6;
            break;
        case 7:
            AspectSlider = (float) 0.7;
            break;
        case 8:
            AspectSlider = (float) 0.8;
            break;    
        case 9:
            AspectSlider = (float) 0.9;
            break;    
        case 10:
            AspectSlider = (float) 1.0;
            break;    
        case 11:
            AspectSlider = (float) 1.1;
            break;    
        case 12:
            AspectSlider = (float) 1.2;
            break;    
        case 13:
            AspectSlider = (float) 1.3;
            break;    
        case 14:
            AspectSlider = (float) 1.4;
            break;    
        case 15:
            AspectSlider = (float) 1.5;
            break;    
        case 16:
            AspectSlider = (float) 1.6;
            break;    
        case 17:
            AspectSlider = (float) 1.7;
            break;    
        case 18:
            AspectSlider = (float) 1.8;
            break;    
        case 19:
            AspectSlider = (float) 1.9;
            break;    
        case 20:
            AspectSlider = (float) 2.222222328186035;
            break;                              
        }
        break;
        case 420:
        ResetAspectClicked = true;
        break;
        case 147:
        EnableFog = boolean;
        break;
        case 359:
        RainbowFog = boolean;
        break;
        case 148:
        FogS = value;
        break;
        case 149:
        FogE = value;
        break;
        case 150:
        switch (value) {               
        case 0:
            SetColorFog = Color::classic();                  
            break;    
        case 1:
            SetColorFog = Color::black();                  
            break;    
        case 2:
            SetColorFog = Color::white();
            break;    
        case 3:
            SetColorFog = Color::red();
            break;    
        case 4:
            SetColorFog = Color::green();
            break;    
        case 5:
            SetColorFog = Color::blue();
            break;    
        case 6:
            SetColorFog = Color::purpleSense();
            break;    
        case 7:
            SetColorFog = Color::yellow();
            break;    
        case 8:
            SetColorFog = Color::magenta();
            break;    
        case 9:
            SetColorFog = Color::gray();
            break;    
        case 10:
            SetColorFog = Color::cyan();
            break;
        case 11:
            SetColorFog = Color::amber();
            break;
        case 12:
            SetColorFog = Color::aqua();
            break;
        case 13:
            SetColorFog = Color::beige();
            break;
        case 14:
            SetColorFog = Color::chartreuse();
            break;
        case 15:
            SetColorFog = Color::chocolate();
            break;
        case 16:
            SetColorFog = Color::copper();
            break;
        case 17:
            SetColorFog = Color::crimson();
            break;
        case 18:
            SetColorFog = Color::darkgreen();
            break;
        case 19:
            SetColorFog = Color::emerald();
            break;
        case 20:
            SetColorFog = Color::fuchsia();
            break;
        case 21:
            SetColorFog = Color::hotpink();
            break;
        case 22:
            SetColorFog = Color::ivory();
            break;
        case 23:
            SetColorFog = Color::jade();
            break;
        case 24:
            SetColorFog = Color::lavenderblush();
            break;
        case 25:
            SetColorFog = Color::lemonchiffon();
            break;
        case 26:
            SetColorFog = Color::lightblue();
            break;
        case 27:
            SetColorFog = Color::lightcoral();
            break;
        case 28:
            SetColorFog = Color::lightgoldenrodyellow();
            break;
        case 29:
            SetColorFog = Color::lightgreen();
            break;
        case 30:
            SetColorFog = Color::lightpink();
            break;
        case 31:
            SetColorFog = Color::lightsalmon();
            break;
        case 32:
            SetColorFog = Color::limegreen();
            break;
        case 33:
            SetColorFog = Color::mediumblue();
            break;
        case 34:
            SetColorFog = Color::mediumorchid();
            break;
        case 35:
            SetColorFog = Color::mediumseagreen();
            break;
        case 36:
            SetColorFog = Color::midnightblue();
            break;
        case 37:
            SetColorFog = Color::mintcream();
            break;
        case 38:
            SetColorFog = Color::mistyrose();
            break;
        case 39:
            SetColorFog = Color::navajowhite();
            break;
        case 40:
            SetColorFog = Color::olivedrab();
            break;
        case 41:
            SetColorFog = Color::orangered();
            break;
        case 42:
            SetColorFog = Color::papayawhip();
            break;
        case 43:
            SetColorFog = Color::peachpuff();
            break;
        case 44:
            SetColorFog = Color::peru();
            break;
        case 45:
            SetColorFog = Color::plum();
            break;
        case 46:
            SetColorFog = Color::powderblue();
            break;
        case 47:
            SetColorFog = Color::rebeccapurple();
            break;
        case 48:
            SetColorFog = Color::rosybrown();
            break;
        case 49:
            SetColorFog = Color::royalblue();
            break;
        case 50:
            SetColorFog = Color::seashell();
            break;
        case 51:
            SetColorFog = Color::sienna();
            break;
        case 52:
            SetColorFog = Color::skyblue();
            break;
        case 53:
            SetColorFog = Color::slateblue();
            break;
        case 54:
            SetColorFog = Color::slategray();
            break;
        case 55:
            SetColorFog = Color::snow();
            break;
        case 56:
            SetColorFog = Color::springgreen();
            break;
        case 57:
            SetColorFog = Color::steelblue();
            break;
        case 58:
            SetColorFog = Color::tomato();
            break;
        case 59:
            SetColorFog = Color::turquoise();
            break;
        case 60:
            SetColorFog = Color::violetred();
            break;
        case 61:
            SetColorFog = Color::wheat();
            break;
        case 62:
            SetColorFog = Color::yellowgreen();
            break;
        }                
        break;
        case 392:
        SkyBoxColor = boolean;
        break;
        case 393:
        switch (value) {               
        case 0:
            SkyColor = Color:: defaultDust();                  
            break;    
        case 1:
            SkyColor = Color::black();                  
            break;    
        case 2:
            SkyColor = Color::white();
            break;    
        case 3:
            SkyColor = Color::red();
            break;    
        case 4:
            SkyColor = Color::green();
            break;    
        case 5:
            SkyColor = Color::blue();
            break;    
        case 6:
            SkyColor = Color::purpleSense();
            break;    
        case 7:
            SkyColor = Color::yellow();
            break;    
        case 8:
            SkyColor = Color::magenta();
            break;    
        case 9:
            SkyColor = Color::gray();
            break;    
        case 10:
            SkyColor = Color::cyan();
            break;
        case 11:
            SkyColor = Color::amber();
            break;
        case 12:
            SkyColor = Color::aqua();
            break;
        case 13:
            SkyColor = Color::beige();
            break;
        case 14:
            SkyColor = Color::chartreuse();
            break;
        case 15:
            SkyColor = Color::chocolate();
            break;
        case 16:
            SkyColor = Color::copper();
            break;
        case 17:
            SkyColor = Color::crimson();
            break;
        case 18:
            SkyColor = Color::darkgreen();
            break;
        case 19:
            SkyColor = Color::emerald();
            break;
        case 20:
            SkyColor = Color::fuchsia();
            break;
        case 21:
            SkyColor = Color::hotpink();
            break;
        case 22:
            SkyColor = Color::ivory();
            break;
        case 23:
            SkyColor = Color::jade();
            break;
        case 24:
            SkyColor = Color::lavenderblush();
            break;
        case 25:
            SkyColor = Color::lemonchiffon();
            break;
        case 26:
            SkyColor = Color::lightblue();
            break;
        case 27:
            SkyColor = Color::lightcoral();
            break;
        case 28:
            SkyColor = Color::lightgoldenrodyellow();
            break;
        case 29:
            SkyColor = Color::lightgreen();
            break;
        case 30:
            SkyColor = Color::lightpink();
            break;
        case 31:
            SkyColor = Color::lightsalmon();
            break;
        case 32:
            SkyColor = Color::limegreen();
            break;
        case 33:
            SkyColor = Color::mediumblue();
            break;
        case 34:
            SkyColor = Color::mediumorchid();
            break;
        case 35:
            SkyColor = Color::mediumseagreen();
            break;
        case 36:
            SkyColor = Color::midnightblue();
            break;
        case 37:
            SkyColor = Color::mintcream();
            break;
        case 38:
            SkyColor = Color::mistyrose();
            break;
        case 39:
            SkyColor = Color::navajowhite();
            break;
        case 40:
            SkyColor = Color::olivedrab();
            break;
        case 41:
            SkyColor = Color::orangered();
            break;
        case 42:
            SkyColor = Color::papayawhip();
            break;
        case 43:
            SkyColor = Color::peachpuff();
            break;
        case 44:
            SkyColor = Color::peru();
            break;
        case 45:
            SkyColor = Color::plum();
            break;
        case 46:
            SkyColor = Color::powderblue();
            break;
        case 47:
            SkyColor = Color::rebeccapurple();
            break;
        case 48:
            SkyColor = Color::rosybrown();
            break;
        case 49:
            SkyColor = Color::royalblue();
            break;
        case 50:
            SkyColor = Color::seashell();
            break;
        case 51:
            SkyColor = Color::sienna();
            break;
        case 52:
            SkyColor = Color::skyblue();
            break;
        case 53:
            SkyColor = Color::slateblue();
            break;
        case 54:
            SkyColor = Color::slategray();
            break;
        case 55:
            SkyColor = Color::snow();
            break;
        case 56:
            SkyColor = Color::springgreen();
            break;
        case 57:
            SkyColor = Color::steelblue();
            break;
        case 58:
            SkyColor = Color::tomato();
            break;
        case 59:
            SkyColor = Color::turquoise();
            break;
        case 60:
            SkyColor = Color::violetred();
            break;
        case 61:
            SkyColor = Color::wheat();
            break;
        case 62:
            SkyColor = Color::yellowgreen();
            break;
        }                
        break;
        case 394:
        RainbowSky = boolean;
        break;
        case 395:
        skyRainbowSpeed = value;
        break;
        case 127:
        IsPlaySpeedStripes = boolean;
        break;
        case 128:
        IsStopSpeedStripes = boolean;
        break;
        case 65:
        IsApplyFollow = boolean;
        break;  
        case 66:
        IsApplyStop = boolean;
        break;    
        case 67:
        IsOnReset = boolean;
        break;     
        case 68:
        CameraShakeDurationSlider = value;
        break;
        case 260:
        CameraShakePowerSlider = value;
        break;
        case 289:
        CameraTiltSlider = value;
        break;
        case 231:
        IsOnCharacterImpact = boolean;
        break;
        case 380:
        SpawnReviveEffect = true;
        break;
        case 381:
        TogglePlaySpeedStripes = true;
        break;
        case 382:
        ToggleStopSpeedStripes = true;
        break;
        case 52:
        IsNoShadow = boolean;
        break;
        case 53:
        IsShowDizzyStars = boolean;
        break;
        case 54:
        IsShowHoverboardCrashEffect = boolean;
        break;
        case 55:
        IsShowRollDirt = boolean;
        break;      
        case 56:
        IsShowBushLeaves = boolean;
        break;    
        case 57:
        IsShowGrind = boolean;
        break;
        case 58:
        IsShowFlightPuffEffect = boolean;
        break;
        case 59:
        IsShowPogostickEffects = boolean;
        break;
        case 60:
        IsShowScoreBoosterEffects = boolean;
        break;     
        case 61:
        IsShowReviveEffect = boolean;
        break;
        case 204:
        IsShowSprayCan = boolean;
        break;
        case 62:
        IsOnEnablePickupAnimation = boolean;
        break;     
        case 383:
        RollRockSize = value2;
        break;
        case 384:
        RollDustSize = value2;
        break;
        case 385:
        LeavesSize = value2;
        break;
        case 386:
        ChangeDustColor = boolean;
        break;
        case 387:
        switch (value) {               
        case 0:
            SetColorDust = Color:: defaultDust();                  
            break;    
        case 1:
            SetColorDust = Color::black();                  
            break;    
        case 2:
            SetColorDust = Color::white();
            break;    
        case 3:
            SetColorDust = Color::red();
            break;    
        case 4:
            SetColorDust = Color::green();
            break;    
        case 5:
            SetColorDust = Color::blue();
            break;    
        case 6:
            SetColorDust = Color::purpleSense();
            break;    
        case 7:
            SetColorDust = Color::yellow();
            break;    
        case 8:
            SetColorDust = Color::magenta();
            break;    
        case 9:
            SetColorDust = Color::gray();
            break;    
        case 10:
            SetColorDust = Color::cyan();
            break;
        case 11:
            SetColorDust = Color::amber();
            break;
        case 12:
            SetColorDust = Color::aqua();
            break;
        case 13:
            SetColorDust = Color::beige();
            break;
        case 14:
            SetColorDust = Color::chartreuse();
            break;
        case 15:
            SetColorDust = Color::chocolate();
            break;
        case 16:
            SetColorDust = Color::copper();
            break;
        case 17:
            SetColorDust = Color::crimson();
            break;
        case 18:
            SetColorDust = Color::darkgreen();
            break;
        case 19:
            SetColorDust = Color::emerald();
            break;
        case 20:
            SetColorDust = Color::fuchsia();
            break;
        case 21:
            SetColorDust = Color::hotpink();
            break;
        case 22:
            SetColorDust = Color::ivory();
            break;
        case 23:
            SetColorDust = Color::jade();
            break;
        case 24:
            SetColorDust = Color::lavenderblush();
            break;
        case 25:
            SetColorDust = Color::lemonchiffon();
            break;
        case 26:
            SetColorDust = Color::lightblue();
            break;
        case 27:
            SetColorDust = Color::lightcoral();
            break;
        case 28:
            SetColorDust = Color::lightgoldenrodyellow();
            break;
        case 29:
            SetColorDust = Color::lightgreen();
            break;
        case 30:
            SetColorDust = Color::lightpink();
            break;
        case 31:
            SetColorDust = Color::lightsalmon();
            break;
        case 32:
            SetColorDust = Color::limegreen();
            break;
        case 33:
            SetColorDust = Color::mediumblue();
            break;
        case 34:
            SetColorDust = Color::mediumorchid();
            break;
        case 35:
            SetColorDust = Color::mediumseagreen();
            break;
        case 36:
            SetColorDust = Color::midnightblue();
            break;
        case 37:
            SetColorDust = Color::mintcream();
            break;
        case 38:
            SetColorDust = Color::mistyrose();
            break;
        case 39:
            SetColorDust = Color::navajowhite();
            break;
        case 40:
            SetColorDust = Color::olivedrab();
            break;
        case 41:
            SetColorDust = Color::orangered();
            break;
        case 42:
            SetColorDust = Color::papayawhip();
            break;
        case 43:
            SetColorDust = Color::peachpuff();
            break;
        case 44:
            SetColorDust = Color::peru();
            break;
        case 45:
            SetColorDust = Color::plum();
            break;
        case 46:
            SetColorDust = Color::powderblue();
            break;
        case 47:
            SetColorDust = Color::rebeccapurple();
            break;
        case 48:
            SetColorDust = Color::rosybrown();
            break;
        case 49:
            SetColorDust = Color::royalblue();
            break;
        case 50:
            SetColorDust = Color::seashell();
            break;
        case 51:
            SetColorDust = Color::sienna();
            break;
        case 52:
            SetColorDust = Color::skyblue();
            break;
        case 53:
            SetColorDust = Color::slateblue();
            break;
        case 54:
            SetColorDust = Color::slategray();
            break;
        case 55:
            SetColorDust = Color::snow();
            break;
        case 56:
            SetColorDust = Color::springgreen();
            break;
        case 57:
            SetColorDust = Color::steelblue();
            break;
        case 58:
            SetColorDust = Color::tomato();
            break;
        case 59:
            SetColorDust = Color::turquoise();
            break;
        case 60:
            SetColorDust = Color::violetred();
            break;
        case 61:
            SetColorDust = Color::wheat();
            break;
        case 62:
            SetColorDust = Color::yellowgreen();
            break;
        }                
        break;
        case 388:
        RainbowDust = boolean;
        break;
        case 389:
        dustRainbowSpeed = value;
        break;
        case 163:
        IsHideDizzyStars = boolean;
        break;
        case 164:
        IsHideBushLeaves = boolean;
        break;
        case 165:
        IsHideRollDirt = boolean;
        break;
        case 166:
        IsHideGrind = boolean;
        break;  
        case 167:
        IsHideAll = boolean;
        break;
        case 119:
        fovvalue = value;
        break;
        case 134:
        BackgroundDistanceSlider = value;
        break;
        case 210:
        isSpinbotX = boolean;       
        break;  
        case 211:
        isSpinbotZ = boolean; 
        break;  
        case 124:
        isSpinbotY = boolean; 
        break; 
        case 212:
        isSpinbotCrazy = boolean; 
        break;  
        case 425:
        isSpinbotSpeedValueX = value; 
        break;
        case 426:
        isSpinbotSpeedValueY = value; 
        break;
        case 427:
        isSpinbotSpeedValueZ = value; 
        break;
        case 276:
        LaneChangeSpinbot = boolean;
        break;
        case 70:
        switch(value) {
            case 1:
                timescalevalue = 0;
                break;
            case 2:
                timescalevalue = 0.75f;
                break;
            case 3:
                timescalevalue = 0.50f;
                break;
            case 4:
                timescalevalue = 0.40f;
                break;
            case 5:
                timescalevalue = 0.25f;
                break;
            case 6:
                timescalevalue = 0.20f;
                break;
            case 7:
                timescalevalue = 0.10f;
                break;
            case 8:
                timescalevalue = 0.05f;
                break;
            case 9:
                timescalevalue = 1.50f;
                break;
            case 10:
                timescalevalue = 2.00f;
                break;
            case 11:
                timescalevalue = 2.50f;
                break;
            case 12:
                timescalevalue = 3.00f;
                break;
            case 13:
                timescalevalue = 5.00f;
                break;
            case 14:
                timescalevalue = 10.00f;
                break;
        }
        break;         
        case 277:
        timescalevalue = value2;
        break;
        case 284:
        timescaleaudio = value2;
        break;
        case 307:
        FrameAdvance = boolean;
        break;
        case 308:
        isAdvance = true;
        break;
        case 315:
        ForwardFramesSlider = value;
        break;
        case 71:
        IsNoclipEnabled = boolean;
        break;
        case 72:
        IsPickUpHitPickups = boolean;
        break;          
        case 73:
        IsOnPickedUp = boolean;
        break;         
        case 74:
        IsPickUp = boolean;
        break;  
        case 75:
        IsPickUpPogostick = boolean;
        break;     
        case 397:
        switch (value) {
            case 0:
                MacrobotRecordingMode = false;
                MacrobotPlaybackMode = false;
                if (set_targetFrameRate) set_targetFrameRate(-1);
                break;
            case 1:
                MacrobotRecordingMode = true;
                MacrobotPlaybackMode = false;
                if (set_targetFrameRate) set_targetFrameRate(60);
                break;
            case 2:
                MacrobotRecordingMode = false;
                MacrobotPlaybackMode = true;
                if (set_targetFrameRate) set_targetFrameRate(60);
                if (MacroBotRecordedSeed != 0) {
                    SetSeedsInput = MacroBotRecordedSeed;
                }
                break;
            default:
                MacrobotRecordingMode = false;
                MacrobotPlaybackMode = false;
                MacrobotRenderMode = false;
                if (set_targetFrameRate) set_targetFrameRate(-1);
                break;
        }
        break;
        case 700:
        MacroBotSaveRequested = true;
        break;
        case 701:
        MacroBotLoadRequested = true;
        break;
        case 702:
        MacroBotClearRequested = true;
        break;
        case 401:
        ChaosMirrorControls = boolean;
        break;
        case 402:
        ChaosAutoSwipe = boolean;
        break;
        case 333:
        ShowCurrentSeeds = boolean;
        break;
        case 334:
        DisplaySwipeCounter = boolean;
        break;
        case 357: 
        DisplaySwipePerSecond = boolean;
        break;
        case 358:
        Combine = boolean;
        break;
        case 338:
        DisplayRunTime = boolean;
        break;
        case 351:
        switch (value) {   
        case 1:
        SetColorText = Color::Black();                  
        break;    
        case 2:
        SetColorText = Color::White();
        break;    
        case 3:
        SetColorText = Color::Red();
        break;    
        case 4:
        SetColorText = Color::Green();
        break;    
        case 5:
        SetColorText = Color::Blue();
        break;    
        case 6:
        SetColorText = Color::Yellow();
        break;    
        case 7:
        SetColorText = Color::Cyan();
        break;    
        case 8:
        SetColorText = Color::Magenta();
        break;    
        }                
        break;
        case 352:
        TextSize = value;
        break;
        case 355:
        DisplaySystemTime = boolean;
        break;
        case 398:
        ShowMacrobotInfo = boolean;
        break;
        case 399:
        TextBold = boolean;
        break;
        case 400:
        TextOutline = boolean;
        break;
        case 417:
        ShowPlayerPosition = boolean;
        break;
        case 602:
        ShowCheatIndicator = boolean;
        break;
        case 604:
        SyncAudioWithTimescale = boolean;
        break;
        case 86:
        PowerupLevelSlider = value;
        break; 
        case 253:
        UnlimitedPowerup = boolean;   
        break;
        case 254:
        NoHoverboardCooldown = boolean;   
        break;
        case 87:
        Isget_ShouldHideIndicator = boolean;
        break;
        case 88:
        Isget_WithinHeadstartTimer = boolean;
        break;
        case 89:
        Isget_WithinBoosterTimer = boolean;
        break;
        case 90:
        Isget_CanUseBooster = boolean;
        break;        
        case 91:
        IsShowHoverboard = boolean;
        break;
        case 92:
        IsShowHoverboardV2 = boolean;
        break;
        case 93:
        IsTryToActivateHoverboard = boolean;
        break;
        case 94:
        IsShowSneakers = boolean;
        break;
        case 95:
        IsShowSneakersV2 = boolean;
        break;
        case 96:
        IsFinishFlight = boolean;
        break;
        case 97:
        IsShowFlight = boolean;
        break;
        case 98:
        IsSetFlightState = boolean;
        break;
        case 99:
        IsShowPogostick = boolean;
        break;
        case 100:
        IsSetPogostickState = boolean;
        break;
        case 101:
        IsShowMagnet = boolean;
        break;
        case 102:
        IsSetMagnetState = boolean;
        break;
        case 103:
        IsStartMagnetizer = boolean;
        break;
        case 298:
        PogoStickJumpHeightSlider = value;
        break;
        case 299:
        PogoStickJumpDistanceSlider = value;
        break;
        case 300: 
        PogoStickJumpApexTime = value;
        break;
        case 301:
        PogoStickCoinsRows = value;
        break;
        case 302:
        PogoStickZStart = value;
        break;
        case 303:
        PogoStickZEnd = value;
        break;
        case 304:
        PogoStickYOffset = value;
        break;
        case 316:
        JetpackTargetHeight = value;
        break;
        case 317:
        JetpackHeightAdjustmentTime = value;
        break;
        case 318:
        JetpackCoinZStartPosition = value;
        break;
        case 319:
        JetpackCoinYPosition = value;
        break;
        case 320:
        JetpackDistanceBetweenCoins = value;
        break;
        case 321:
        JetpackCoinsBetweenPathNodes = value;
        break;
        case 278:
        CoinsRush = boolean;
        break;
        case 279:
        PowerType = value;
        break;
        case 280:
        SpawnPowerUp = !SpawnPowerUp;
        break;
        case 281:
        switch (value) {
        case 0: 
        GoldenStartType = 0; 
        break;
        case 1: 
        GoldenStartType = 1; 
        break;
        case 2: 
        GoldenStartType = 2; 
        break;
        }
        break;
        case 200:
        IsOnTeleportEffectActivated = boolean;
        break;  
        case 201:
        IsOnGliderEffectActivated = boolean;
        break;  
        case 202:
        IsOnLowriderEffectActivated = boolean;
        break;  
        case 203:
        IsOnSpeedupEffectActivated = boolean;
        break;  
        case 285:
        IsAnimateButtonGlow = boolean;
        break;
        case 193:
        IsHandleMagnetPickedUp = boolean;
        break;  
        case 194:
        IsHandleJetpackPickedUp = boolean;
        break;  
        case 195:
        IsHandleSuperSneakersPickedUp = boolean;
        break;  
        case 196:
        IsHandleDoubleScorePickedUp = boolean;
        break;  
        case 197:
        IsHandleMysteryPowerupPickedUp = boolean;
        break;  
        case 198:
        IsHandlePogostickPickedUp = boolean;
        break;
        case 133:
        IsSpawnLoadedHoverboard = boolean;
        break;  
        case 391: {
        Magnet = false;
        Jetpack = false;
        Sneakers = false;
        DoubleScore = false;
        Hoverboard = false;
        Pogostick = false;
        MysteryPowerup = false;
        switch (value) {
            case 1: Magnet = true; break;
            case 2: Jetpack = true; break;
            case 3: Sneakers = true; break;
            case 4: DoubleScore = true; break;
            case 5: Pogostick = true; break;
            case 6: MysteryPowerup = true; break;
            default: break;
        }
        break;
        }
        case 283:
        IsSneakersAnimations = boolean;
        break;
        case 173:
        IsSpawnCoin = boolean;
        break;  
        case 104:
        IsUpdate_GuardAndDogBehaviour = boolean;
        break;  
        case 105:
        IsHandleOnCharacterStumbleRecovered = boolean;
        break;
        case 106:
        ChasePoliceman = boolean;                      
        break;
        case 261:
        PlayAsPoliceman = boolean;
        break;
        case 209:
        ZeroReactionDelay = boolean;
        break;
        case 232:
        switch (value) {   
            case 0:
                isLocalPoliceSizeX = (float) 0.1;
                break;
            case 1:
                isLocalPoliceSizeX = (float) 0.2;
                break;
            case 2:
                isLocalPoliceSizeX = (float) 0.3;
                break;
            case 3:
                isLocalPoliceSizeX = (float) 0.4;
                break;
            case 4:
                isLocalPoliceSizeX = (float) 0.5;
                break;
            case 5:
                isLocalPoliceSizeX = (float) 0.6;
                break;
            case 6:
                isLocalPoliceSizeX = (float) 0.7;
                break;     
            case 7:
                isLocalPoliceSizeX = (float) 0.8;
                break;
            case 8:
                isLocalPoliceSizeX = (float) 0.9;
                break;
            case 9:
                isLocalPoliceSizeX = (float) 1;
                break;
            case 10:
                isLocalPoliceSizeX = (float) 2;
                break;
            case 11:
                isLocalPoliceSizeX = (float) 3;
                break;
            case 12:
                isLocalPoliceSizeX = (float) 4;
                break;
            case 13:
                isLocalPoliceSizeX = (float) 5;
                break;
        }
        break;
        case 233:
        switch (value) {   
            case 0:
                isLocalPoliceSizeY = (float) 0.1;
                break;
            case 1:
                isLocalPoliceSizeY = (float) 0.2;
                break;
            case 2:
                isLocalPoliceSizeY = (float) 0.3;
                break;
            case 3:
                isLocalPoliceSizeY = (float) 0.4;
                break;
            case 4:
                isLocalPoliceSizeY = (float) 0.5;
                break;
            case 5:
                isLocalPoliceSizeY = (float) 0.6;
                break;
            case 6:
                isLocalPoliceSizeY = (float) 0.7;
                break;     
            case 7:
                isLocalPoliceSizeY = (float) 0.8;
                break;
            case 8:
                isLocalPoliceSizeY = (float) 0.9;
                break;
            case 9:
                isLocalPoliceSizeY = (float) 1;
                break;
            case 10:
                isLocalPoliceSizeY = (float) 2;
                break;
            case 11:
                isLocalPoliceSizeY = (float) 3;
                break;
            case 12:
                isLocalPoliceSizeY = (float) 4;
                break;
            case 13:
                isLocalPoliceSizeY = (float) 5;
                break;
        }
        break;
        case 234:
        switch (value) {   
            case 0:
                isLocalPoliceSizeZ = (float) 0.1;
                break;
            case 1:
                isLocalPoliceSizeZ = (float) 0.2;
                break;
            case 2:
                isLocalPoliceSizeZ = (float) 0.3;
                break;
            case 3:
                isLocalPoliceSizeZ = (float) 0.4;
                break;
            case 4:
                isLocalPoliceSizeZ = (float) 0.5;
                break;
            case 5:
                isLocalPoliceSizeZ = (float) 0.6;
                break;
            case 6:
                isLocalPoliceSizeZ = (float) 0.7;
                break;     
            case 7:
                isLocalPoliceSizeZ = (float) 0.8;
                break;
            case 8:
                isLocalPoliceSizeZ = (float) 0.9;
                break;
            case 9:
                isLocalPoliceSizeZ = (float) 1;
                break;
            case 10:
                isLocalPoliceSizeZ = (float) 2;
                break;
            case 11:
                isLocalPoliceSizeZ = (float) 3;
                break;
            case 12:
                isLocalPoliceSizeZ = (float) 4;
                break;
            case 13:
                isLocalPoliceSizeZ = (float) 5;
                break;
        }
        break;
        case 235:
        IsSpinbotPoliceX = boolean;
        break;
        case 236:
        IsSpinbotPoliceY = boolean;
        break;
        case 237:
        IsSpinbotPoliceZ = boolean;
        break;
        case 238:
        IsSpinbotPoliceCrazy = boolean;
        break;       
        case 421:
        AnimationSpeedValuePolice = value2;
        break;
        case 422:
        AnimationSpeedValueDog = value2;
        break;
        case 343:
            PoliceRotation = boolean;
            if (!PoliceRotation) {
            RPoliceX = 0.0f;
            RPoliceY = 0.0f;
            RPoliceZ = 0.0f;
            }          
            break;
            case 344:
            RPoliceY = value;
            break;
            case 345:
            RPoliceZ = value;
            break;
            case 346:
            RPoliceX = value;
            break;
        case 500:
        isPoliceSpinbotSpeedValueX = value;  
        break;  
        case 501:
        isPoliceSpinbotSpeedValueY = value;  
        break; 
        case 502:
        isPoliceSpinbotSpeedValueZ = value;  
        break; 
        case 110:
        IsJump = boolean;
        break;
        case 111:
        IsDive = boolean;
        break;
        case 112:
        IsChangeLane = boolean;
        break; 
        case 375:
        SpeedMania = boolean;
        break; 
        case 356:
        ChallengeOne = boolean;
        break;
        case 373:
        CoinSpeedupChallenge = boolean;
        break;     
        case 506:
        Freecam = boolean;
        FreecamInitialized = false;
        break;
        case 507:
        ChangeAudioSpeed = boolean;
        break;
        case 508:
        LegacyMusicMechanic = boolean;
        break;
        case 510:
        ChangeGUIColor = boolean;
        break;
        case 511:
        switch (value) {               
        case 0:
            ColorGui = Color:: defaultDust();                  
            break;    
        case 1:
            ColorGui = Color::black();                  
            break;    
        case 2:
            ColorGui = Color::white();
            break;    
        case 3:
            ColorGui = Color::red();
            break;    
        case 4:
            ColorGui = Color::green();
            break;    
        case 5:
            ColorGui = Color::blue();
            break;    
        case 6:
            ColorGui = Color::purpleSense();
            break;    
        case 7:
            ColorGui = Color::yellow();
            break;    
        case 8:
            ColorGui = Color::magenta();
            break;    
        case 9:
            ColorGui = Color::gray();
            break;    
        case 10:
            ColorGui = Color::cyan();
            break;
        case 11:
            ColorGui = Color::amber();
            break;
        case 12:
            ColorGui = Color::aqua();
            break;
        case 13:
            ColorGui = Color::beige();
            break;
        case 14:
            ColorGui = Color::chartreuse();
            break;
        case 15:
            ColorGui = Color::chocolate();
            break;
        case 16:
            ColorGui = Color::copper();
            break;
        case 17:
            ColorGui = Color::crimson();
            break;
        case 18:
            ColorGui = Color::darkgreen();
            break;
        case 19:
            ColorGui = Color::emerald();
            break;
        case 20:
            ColorGui = Color::fuchsia();
            break;
        case 21:
            ColorGui = Color::hotpink();
            break;
        case 22:
            ColorGui = Color::ivory();
            break;
        case 23:
            ColorGui = Color::jade();
            break;
        case 24:
            ColorGui = Color::lavenderblush();
            break;
        case 25:
            ColorGui = Color::lemonchiffon();
            break;
        case 26:
            ColorGui = Color::lightblue();
            break;
        case 27:
            ColorGui = Color::lightcoral();
            break;
        case 28:
            ColorGui = Color::lightgoldenrodyellow();
            break;
        case 29:
            ColorGui = Color::lightgreen();
            break;
        case 30:
            ColorGui = Color::lightpink();
            break;
        case 31:
            ColorGui = Color::lightsalmon();
            break;
        case 32:
            ColorGui = Color::limegreen();
            break;
        case 33:
            ColorGui = Color::mediumblue();
            break;
        case 34:
            ColorGui = Color::mediumorchid();
            break;
        case 35:
            ColorGui = Color::mediumseagreen();
            break;
        case 36:
            ColorGui = Color::midnightblue();
            break;
        case 37:
            ColorGui = Color::mintcream();
            break;
        case 38:
            ColorGui = Color::mistyrose();
            break;
        case 39:
            ColorGui = Color::navajowhite();
            break;
        case 40:
            ColorGui = Color::olivedrab();
            break;
        case 41:
            ColorGui = Color::orangered();
            break;
        case 42:
            ColorGui = Color::papayawhip();
            break;
        case 43:
            ColorGui = Color::peachpuff();
            break;
        case 44:
            ColorGui = Color::peru();
            break;
        case 45:
            ColorGui = Color::plum();
            break;
        case 46:
            ColorGui = Color::powderblue();
            break;
        case 47:
            ColorGui = Color::rebeccapurple();
            break;
        case 48:
            ColorGui = Color::rosybrown();
            break;
        case 49:
            ColorGui = Color::royalblue();
            break;
        case 50:
            ColorGui = Color::seashell();
            break;
        case 51:
            ColorGui = Color::sienna();
            break;
        case 52:
            ColorGui = Color::skyblue();
            break;
        case 53:
            ColorGui = Color::slateblue();
            break;
        case 54:
            ColorGui = Color::slategray();
            break;
        case 55:
            ColorGui = Color::snow();
            break;
        case 56:
            ColorGui = Color::springgreen();
            break;
        case 57:
            ColorGui = Color::steelblue();
            break;
        case 58:
            ColorGui = Color::tomato();
            break;
        case 59:
            ColorGui = Color::turquoise();
            break;
        case 60:
            ColorGui = Color::violetred();
            break;
        case 61:
            ColorGui = Color::wheat();
            break;
        case 62:
            ColorGui = Color::yellowgreen();
            break;
        }                
        break;
        case 512:
        RainbowGUIColor = boolean;
        break;
        case 513:
        guiRainbowSpeed = value;
        break;
        case 514: 
        {
            switch (value) {
                case 1: SwipeAnchor = Anchor::TOP_LEFT; break;
                case 2: SwipeAnchor = Anchor::TOP_CENTER; break;
                case 3: SwipeAnchor = Anchor::TOP_RIGHT; break;
                case 4: SwipeAnchor = Anchor::CENTER_LEFT; break;
                case 5: SwipeAnchor = Anchor::CENTER; break;
                case 6: SwipeAnchor = Anchor::CENTER_RIGHT; break;
                case 7: SwipeAnchor = Anchor::BOTTOM_LEFT; break;
                case 8: SwipeAnchor = Anchor::BOTTOM_CENTER; break;
                case 9: SwipeAnchor = Anchor::BOTTOM_RIGHT; break;
            }
            break;
        }
        case 515: 
        {
            switch (value) {
                case 1: SeedAnchor = Anchor::TOP_LEFT; break;
                case 2: SeedAnchor = Anchor::TOP_CENTER; break;
                case 3: SeedAnchor = Anchor::TOP_RIGHT; break;
                case 4: SeedAnchor = Anchor::CENTER_LEFT; break;
                case 5: SeedAnchor = Anchor::CENTER; break;
                case 6: SeedAnchor = Anchor::CENTER_RIGHT; break;
                case 7: SeedAnchor = Anchor::BOTTOM_LEFT; break;
                case 8: SeedAnchor = Anchor::BOTTOM_CENTER; break;
                case 9: SeedAnchor = Anchor::BOTTOM_RIGHT; break;
            }
            break;
        }
        case 516: 
        {
            switch (value) {
                case 1: SpeedrunTimeAnchor = Anchor::TOP_LEFT; break;
                case 2: SpeedrunTimeAnchor = Anchor::TOP_CENTER; break;
                case 3: SpeedrunTimeAnchor = Anchor::TOP_RIGHT; break;
                case 4: SpeedrunTimeAnchor = Anchor::CENTER_LEFT; break;
                case 5: SpeedrunTimeAnchor = Anchor::CENTER; break;
                case 6: SpeedrunTimeAnchor = Anchor::CENTER_RIGHT; break;
                case 7: SpeedrunTimeAnchor = Anchor::BOTTOM_LEFT; break;
                case 8: SpeedrunTimeAnchor = Anchor::BOTTOM_CENTER; break;
                case 9: SpeedrunTimeAnchor = Anchor::BOTTOM_RIGHT; break;
            }
            break;
        }
        case 517: 
        {
            switch (value) {
                case 1: TimeAnchor = Anchor::TOP_LEFT; break;
                case 2: TimeAnchor = Anchor::TOP_CENTER; break;
                case 3: TimeAnchor = Anchor::TOP_RIGHT; break;
                case 4: TimeAnchor = Anchor::CENTER_LEFT; break;
                case 5: TimeAnchor = Anchor::CENTER; break;
                case 6: TimeAnchor = Anchor::CENTER_RIGHT; break;
                case 7: TimeAnchor = Anchor::BOTTOM_LEFT; break;
                case 8: TimeAnchor = Anchor::BOTTOM_CENTER; break;
                case 9: TimeAnchor = Anchor::BOTTOM_RIGHT; break;
            }
            break;
        }
        case 518: 
        {
            switch (value) {
                case 1: MacrobotAnchor = Anchor::TOP_LEFT; break;
                case 2: MacrobotAnchor = Anchor::TOP_CENTER; break;
                case 3: MacrobotAnchor = Anchor::TOP_RIGHT; break;
                case 4: MacrobotAnchor = Anchor::CENTER_LEFT; break;
                case 5: MacrobotAnchor = Anchor::CENTER; break;
                case 6: MacrobotAnchor = Anchor::CENTER_RIGHT; break;
                case 7: MacrobotAnchor = Anchor::BOTTOM_LEFT; break;
                case 8: MacrobotAnchor = Anchor::BOTTOM_CENTER; break;
                case 9: MacrobotAnchor = Anchor::BOTTOM_RIGHT; break;
            }
            break;
        }
        case 519: 
        {
            switch (value) {
                case 1: PlayerPosAnchor = Anchor::TOP_LEFT; break;
                case 2: PlayerPosAnchor = Anchor::TOP_CENTER; break;
                case 3: PlayerPosAnchor = Anchor::TOP_RIGHT; break;
                case 4: PlayerPosAnchor = Anchor::CENTER_LEFT; break;
                case 5: PlayerPosAnchor = Anchor::CENTER; break;
                case 6: PlayerPosAnchor = Anchor::CENTER_RIGHT; break;
                case 7: PlayerPosAnchor = Anchor::BOTTOM_LEFT; break;
                case 8: PlayerPosAnchor = Anchor::BOTTOM_CENTER; break;
                case 9: PlayerPosAnchor = Anchor::BOTTOM_RIGHT; break;
            }
            break;
        }
        case 601: 
        {
            switch (value) {
                case 1: FpsAnchor = Anchor::TOP_LEFT; break;
                case 2: FpsAnchor = Anchor::TOP_CENTER; break;
                case 3: FpsAnchor = Anchor::TOP_RIGHT; break;
                case 4: FpsAnchor = Anchor::CENTER_LEFT; break;
                case 5: FpsAnchor = Anchor::CENTER; break;
                case 6: FpsAnchor = Anchor::CENTER_RIGHT; break;
                case 7: FpsAnchor = Anchor::BOTTOM_LEFT; break;
                case 8: FpsAnchor = Anchor::BOTTOM_CENTER; break;
                case 9: FpsAnchor = Anchor::BOTTOM_RIGHT; break;
            }
            break;
        }
        case 603: 
        {
            switch (value) {
                case 1: CheatIndicatorAnchor = Anchor::TOP_LEFT; break;
                case 2: CheatIndicatorAnchor = Anchor::TOP_CENTER; break;
                case 3: CheatIndicatorAnchor = Anchor::TOP_RIGHT; break;
                case 4: CheatIndicatorAnchor = Anchor::CENTER_LEFT; break;
                case 5: CheatIndicatorAnchor = Anchor::CENTER; break;
                case 6: CheatIndicatorAnchor = Anchor::CENTER_RIGHT; break;
                case 7: CheatIndicatorAnchor = Anchor::BOTTOM_LEFT; break;
                case 8: CheatIndicatorAnchor = Anchor::BOTTOM_CENTER; break;
                case 9: CheatIndicatorAnchor = Anchor::BOTTOM_RIGHT; break;
            }
            break;
        }
        case 520:
        TextRainbow = boolean;
        break;
        case 521:
        TextOpacity = value;
        break;
        case 522:
        TextRainbowSpeed = value;
        break;

      }
    }
__attribute__((constructor))
void lib_main() {
    pthread_t ptid;
    pthread_create(&ptid, NULL, hack_thread, NULL);
}

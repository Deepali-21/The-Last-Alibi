package thelastalibi;
public class Suspect
{
  private String name;
  private String role;
  private String motive;
  private String alibi;
  private boolean murderer;
  
  public Suspect(String name, String role, String motive, String alibi, boolean murderer)
  {
    this.name=name;
    this.role=role;
    this.motive=motive;
    this.alibi=alibi;
    this.murderer=murderer;
  }
  
  public String getName()
  {
    return name;
  }
  public String getRole()
  {
    return role;
  }
  public String getMotive()
  {
    return motive;
  }
  public String getAlibi()
  {
    return alibi;
  }
  public boolean isMurderer()
  {
    return murderer;
  }
  
  public String getResponse(String question)
  {
    if(question.equals("Motive"))
    {
      return motive;
    }
    else if (question.equals("Alibi"))
    {
      return alibi;
    }
    else if (question.equals("Suspicious Activity"))
    {
      if(name.equals("Arthur Wilson"))
      {
        return "I was in the library all evening. " + "I have nothing to hide.";
      }
      else if(name.equals("Elena Blackwood"))
      {
        return "I heard an argument earlier, " + "but I was in my bedroom";
      }
      else
      {
        return "I noticed Arthur leaving the " + "library, but I did not think " + "much of it.";
      }
    }
    return "I have nothing more to say.";
  }
  
  public String toString()
  {
    return name;
  }
  
  public static Suspect[] getSuspects()
  {
    Suspect[] suspects= new Suspect[3];
    suspects[0]= new Suspect ("Arthur Wilson", "Business Partner", "He was secrectly stealing company money.", "Claims he was in the library during the murder.", true);
    suspects[1]= new Suspect ("Elena Blackwood", "Wife", "She would inherit a large portion of Richard's wealth.", "Claims she was in her bedroom.", false);
    suspects[2]= new Suspect ("Daniel Blackwood", "Nephew", "He was involved in a family inheritance dispute.", "Claims he was outside in the garden.", false);
    return suspects;
  }
} 
  
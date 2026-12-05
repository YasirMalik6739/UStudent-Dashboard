const API_BASE_URL =
  import.meta.env.VITE_API_URL || "https://ustudent-java-backend.onrender.com";

export const JAVA_API_URL = `${API_BASE_URL}/api/students`;

// Core Java Backend se students ka data laane ke liye
export async function fetchStudentsFromJava() {
  try {
    const response = await fetch(JAVA_API_URL);
    if (!response.ok) throw new Error("Server response error");
    return await response.json();
  } catch (error) {
    console.error("Java Backend se connect nahi ho paya:", error);
    return [];
  }
}

// Core Java Backend mein naya student bhejne ke liye
export async function addStudentToJava(student: {
  id: string;
  name: string;
  course: string;
  attendance: number;
  cgpa: number;
}) {
  const response = await fetch(JAVA_API_URL, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(student),
  });
  return await response.json();
}